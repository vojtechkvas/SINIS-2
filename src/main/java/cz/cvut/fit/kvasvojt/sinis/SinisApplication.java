package cz.cvut.fit.kvasvojt.sinis;

import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.*;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.DormitoryEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.PreferredLangEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.*;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.MembershipTypeRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.repository.SemesterRepository;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.ResourceRepository;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.enums.StuffTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.stuff.repository.StuffRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class SinisApplication {

    private final SemesterRepository semesterRepository;
    private final CountryRepository countryRepository;
    private final RoomRepository roomRepository;
    private final RoleAssignmentRepository roleAssignmentRepository;
    private final RoleRepository roleRepository;
    private final MemberRepository memberRepository;
    private final MemberService memberService;
    private final UniversityRepository universityRepository;
    private final FacultyRepository facultyRepository;
    private final MembershipTypeRepository membershipTypeRepository;
    private final ResourceRepository resourceRepository;
    private final StuffRepository stuffRepository;


    public SinisApplication(SemesterRepository semesterRepository, CountryRepository countryRepository, RoomRepository roomRepository, RoleAssignmentRepository roleAssignmentRepository, RoleRepository roleRepository, MemberRepository memberRepository, MemberService memberService, UniversityRepository universityRepository, FacultyRepository facultyRepository, MembershipTypeRepository membershipTypeRepository, ResourceRepository resourceRepository, StuffRepository stuffRepository) {
        this.semesterRepository = semesterRepository;
        this.countryRepository = countryRepository;
        this.roomRepository = roomRepository;
        this.roleAssignmentRepository = roleAssignmentRepository;
        this.roleRepository = roleRepository;
        this.memberRepository = memberRepository;
        this.memberService = memberService;
        this.universityRepository = universityRepository;
        this.facultyRepository = facultyRepository;
        this.membershipTypeRepository = membershipTypeRepository;
        this.resourceRepository = resourceRepository;
        this.stuffRepository = stuffRepository;
    }


    @PostConstruct
    public void init() {

        countries();


        Member sysMember = new Member(
                "SYSTEM",
                "FOR",
                "INITIALIZATION",
                false,
                null,
                "sys@sys.sys",
                "Something for initialization",
                PreferredLangEnum.CZ,
                "Praha",
                countryRepository.findByCountryShort("CZE").get()
        );
        sysMember.setPassword("$2a$10$V78fkp0V.Qd0KFxVRVDqe.0m6Wdb.ogmXTFdIS2lZAVIlOK16.Hge");

        try {
            sysMember = memberService.create(sysMember);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        Member www = new Member(
                "www",
                "www",
                "www",
                false,
                null,
                "www@www.www",
                "Something for testing",
                PreferredLangEnum.CZ,
                "Praha",
                countryRepository.findByCountryShort("CZE").get()
        );

        www.setIdentityCheck(true);
        www.setIdentityCheckBy(sysMember);
        www.setPassword("$2a$10$V78fkp0V.Qd0KFxVRVDqe.0m6Wdb.ogmXTFdIS2lZAVIlOK16.Hge");

        try {
            www = memberRepository.save(www);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        Member aaa = new Member(
                "aaa",
                "aaa",
                "aaa",
                false,
                null,
                "aaa@aaa.aaa",
                "aaa",
                PreferredLangEnum.CZ,
                "Praha",
                countryRepository.findByCountryShort("CZE").get()
        );

        aaa.setPassword("$2a$10$lokMY84NDBv5z4AzrS.H3euEKx6JYAYh7TTBzwi4bJrDRDAX.dZ0W");

        try {
            aaa = memberRepository.save(aaa);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        roles();

        try {
            roleAssignmentRepository.save(new RoleAssignment(www, "ff", roleRepository.findByType(RoleTypeEnum.GOD_ADMIN).get(), sysMember));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        printerResource(sysMember);
        university();
        room();
        membershipType();
        semester(sysMember);
        stuff(sysMember);
    }

    public void stuff(Member sysMember) {

        List<Stuff> stuffList = new ArrayList<>();

        stuffList.add(new Stuff(StuffTypeEnum.CUP, "Sincoolka plastic cup",1));


        try {
            stuffRepository.saveAll(stuffList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }   public void printerResource(Member sysMember) {

        List<Resource> printerResourceList = new ArrayList<>();

        printerResourceList.add(new Resource(sysMember, "default", PrinterResourceEnum.A4, 0.005, LocalDateTime.of(2023, 1, 1, 0, 0), LocalDateTime.of(2222, 1, 1, 0, 0)));
        printerResourceList.add(new Resource(sysMember, "default", PrinterResourceEnum.A3, 0.005, LocalDateTime.of(2023, 1, 1, 0, 0), LocalDateTime.of(2222, 1, 1, 0, 0)));
        printerResourceList.add(new Resource(sysMember, "default", PrinterResourceEnum.YELLOW, 0.005, LocalDateTime.of(2023, 1, 1, 0, 0), LocalDateTime.of(2222, 1, 1, 0, 0)));
        printerResourceList.add(new Resource(sysMember, "default", PrinterResourceEnum.BLACK, 0.005, LocalDateTime.of(2023, 1, 1, 0, 0), LocalDateTime.of(2222, 1, 1, 0, 0)));
        printerResourceList.add(new Resource(sysMember, "default", PrinterResourceEnum.CYAN, 0.005, LocalDateTime.of(2023, 1, 1, 0, 0), LocalDateTime.of(2222, 1, 1, 0, 0)));
        printerResourceList.add(new Resource(sysMember, "default", PrinterResourceEnum.MAGENTA, 0.005, LocalDateTime.of(2023, 1, 1, 0, 0), LocalDateTime.of(2222, 1, 1, 0, 0)));


        try {
            resourceRepository.saveAll(printerResourceList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    public void countries() {

        List<Country> countryList = new ArrayList<>();

        //  countryList.add(new Country("SYS", "System", ));
        countryList.add(new Country("CZE", "Czech Republic", 500));
        countryList.add(new Country("SK", "Slovakia", 500));
        countryList.add(new Country("FG", "Afghanistan"));
        countryList.add(new Country("LB", "Albania"));
        countryList.add(new Country("LG", "Algeria"));
        countryList.add(new Country("ND", "Andorra"));
        countryList.add(new Country("NG", "Angola"));
        countryList.add(new Country("NT", "Antigua and Barbuda"));
        countryList.add(new Country("RG", "Argentina"));
        countryList.add(new Country("ARM", "Armenia"));
        countryList.add(new Country("ARU", "Aruba"));
        countryList.add(new Country("ASA", "American Samoa"));
        countryList.add(new Country("AUS", "Australia"));
        countryList.add(new Country("AUT", "Austria"));
        countryList.add(new Country("AZE", "Azerbaijan"));
        countryList.add(new Country("BAH", "Bahamas"));
        countryList.add(new Country("BAN", "Bangladesh"));
        countryList.add(new Country("BAR", "Barbados"));
        countryList.add(new Country("BDI", "Burundi"));
        countryList.add(new Country("BEL", "Belgium"));
        countryList.add(new Country("BEN", "Benin"));
        countryList.add(new Country("BER", "Bermuda"));
        countryList.add(new Country("BHU", "Bhutan"));
        countryList.add(new Country("BIH", "Bosnia and Herzegovina"));
        countryList.add(new Country("BIZ", "Belize"));
        countryList.add(new Country("BLR", "Belarus"));
        countryList.add(new Country("BOL", "Bolivia"));
        countryList.add(new Country("BOT", "Botswana"));
        countryList.add(new Country("BRA", "Brazil"));
        countryList.add(new Country("BRN", "Bahrain"));
        countryList.add(new Country("BRU", "Brunei"));
        countryList.add(new Country("BUL", "Bulgaria"));
        countryList.add(new Country("BUR", "Burkina Faso"));
        countryList.add(new Country("CAF", "Central African Republic"));
        countryList.add(new Country("CAM", "Cambodia"));
        countryList.add(new Country("CAN", "Canada"));
        countryList.add(new Country("CAY", "Cayman Islands"));
        countryList.add(new Country("CGO", "Congo"));
        countryList.add(new Country("CHA", "Chad"));
        countryList.add(new Country("CHI", "Chile"));
        countryList.add(new Country("CHN", "China"));
        countryList.add(new Country("CIV", "Ivory Coast"));
        countryList.add(new Country("CMR", "Cameroon"));
        countryList.add(new Country("COD", "DR Congo"));
        countryList.add(new Country("COK", "Cook Islands"));
        countryList.add(new Country("COL", "Colombia"));
        countryList.add(new Country("COM", "Comoros"));
        countryList.add(new Country("CPV", "Cape Verde"));
        countryList.add(new Country("CRC", "Costa Rica"));
        countryList.add(new Country("CRO", "Croatia"));
        countryList.add(new Country("CUB", "Cuba"));
        countryList.add(new Country("CYP", "Cyprus"));
        countryList.add(new Country("DEN", "Denmark"));
        countryList.add(new Country("DJI", "Djibouti"));
        countryList.add(new Country("DMA", "Dominica"));
        countryList.add(new Country("DOM", "Dominican Republic"));
        countryList.add(new Country("ECU", "Ecuador"));
        countryList.add(new Country("EGY", "Egypt"));
        countryList.add(new Country("ERI", "Eritrea"));
        countryList.add(new Country("ESA", "El Salvador"));
        countryList.add(new Country("ESP", "Spain"));
        countryList.add(new Country("EST", "Estonia"));
        countryList.add(new Country("ETH", "Ethiopia"));
        countryList.add(new Country("FIJ", "Fiji"));
        countryList.add(new Country("FIN", "Finland"));
        countryList.add(new Country("FRA", "France"));
        countryList.add(new Country("FSM", "Micronesia"));
        countryList.add(new Country("GAB", "Gabon"));
        countryList.add(new Country("GAM", "Gambia"));
        countryList.add(new Country("GBR", "Great Britain"));
        countryList.add(new Country("GBS", "Guinea-Bissau"));
        countryList.add(new Country("GEO", "Georgia"));
        countryList.add(new Country("GEQ", "Equatorial Guinea"));
        countryList.add(new Country("GER", "Germany"));
        countryList.add(new Country("GHA", "Ghana"));
        countryList.add(new Country("GRE", "Greece"));
        countryList.add(new Country("GRN", "Grenada"));
        countryList.add(new Country("GUA", "Guatemala"));
        countryList.add(new Country("GUI", "Guinea"));
        countryList.add(new Country("GUM", "Guam"));
        countryList.add(new Country("GUY", "Guyana"));
        countryList.add(new Country("HAI", "Haiti"));
        countryList.add(new Country("HKG", "Hong Kong"));
        countryList.add(new Country("HON", "Honduras"));
        countryList.add(new Country("HUN", "Hungary"));
        countryList.add(new Country("INA", "Indonesia"));
        countryList.add(new Country("IND", "India"));
        countryList.add(new Country("IRI", "Iran"));
        countryList.add(new Country("IRL", "Ireland"));
        countryList.add(new Country("IRQ", "Iraq"));
        countryList.add(new Country("ISL", "Iceland"));
        countryList.add(new Country("ISR", "Israel"));
        countryList.add(new Country("ISV", "Virgin Islands"));
        countryList.add(new Country("ITA", "Italy"));
        countryList.add(new Country("IVB", "British Virgin Islands"));
        countryList.add(new Country("JAM", "Jamaica"));
        countryList.add(new Country("JOR", "Jordan"));
        countryList.add(new Country("JPN", "Japan"));
        countryList.add(new Country("KAZ", "Kazakhstan"));
        countryList.add(new Country("KEN", "Kenya"));
        countryList.add(new Country("KGZ", "Kyrgyzstan"));
        countryList.add(new Country("KIR", "Kiribati"));
        countryList.add(new Country("KOR", "South Korea"));
        countryList.add(new Country("KSA", "Saudi Arabia"));
        countryList.add(new Country("KUW", "Kuwait"));
        countryList.add(new Country("LAO", "Laos"));
        countryList.add(new Country("LAT", "Latvia"));
        countryList.add(new Country("LBA", "Libya"));
        countryList.add(new Country("LBR", "Liberia"));
        countryList.add(new Country("LCA", "Saint Lucia"));
        countryList.add(new Country("LES", "Lesotho"));
        countryList.add(new Country("LIB", "Lebanon"));
        countryList.add(new Country("LIE", "Liechtenstein"));
        countryList.add(new Country("LTU", "Lithuania"));
        countryList.add(new Country("LUX", "Luxembourg"));
        countryList.add(new Country("MAD", "Madagascar"));
        countryList.add(new Country("MAR", "Morocco"));
        countryList.add(new Country("MAS", "Malaysia"));
        countryList.add(new Country("MAW", "Malawi"));
        countryList.add(new Country("MDA", "Moldova"));
        countryList.add(new Country("MDV", "Maldives"));
        countryList.add(new Country("MEX", "Mexico"));
        countryList.add(new Country("MGL", "Mongolia"));
        countryList.add(new Country("MHL", "Marshall Islands"));
        countryList.add(new Country("MKD", "Macedonia"));
        countryList.add(new Country("MLI", "Mali"));
        countryList.add(new Country("MLT", "Malta"));
        countryList.add(new Country("MNE", "Montenegro"));
        countryList.add(new Country("MON", "Monaco"));
        countryList.add(new Country("MOZ", "Mozambique"));
        countryList.add(new Country("MRI", "Mauritius"));
        countryList.add(new Country("MTN", "Mauritania"));
        countryList.add(new Country("MYA", "Myanmar"));
        countryList.add(new Country("NAM", "Namibia"));
        countryList.add(new Country("NCA", "Nicaragua"));
        countryList.add(new Country("NED", "Netherlands"));
        countryList.add(new Country("NEP", "Nepal"));
        countryList.add(new Country("NGR", "Nigeria"));
        countryList.add(new Country("NIG", "Niger"));
        countryList.add(new Country("NOR", "Norway"));
        countryList.add(new Country("NRU", "Nauru"));
        countryList.add(new Country("NZL", "New Zealand"));
        countryList.add(new Country("OMA", "Oman"));
        countryList.add(new Country("PAK", "Pakistan"));
        countryList.add(new Country("PAN", "Panama"));
        countryList.add(new Country("PAR", "Paraguay"));
        countryList.add(new Country("PER", "Peru"));
        countryList.add(new Country("PHI", "Philippines"));
        countryList.add(new Country("PLE", "Palestine"));
        countryList.add(new Country("PLW", "Palau"));
        countryList.add(new Country("PNG", "Papua New Guinea"));
        countryList.add(new Country("POL", "Poland"));
        countryList.add(new Country("POR", "Portugal"));
        countryList.add(new Country("PRK", "North Korea"));
        countryList.add(new Country("PUR", "Puerto Rico"));
        countryList.add(new Country("QAT", "Qatar"));
        countryList.add(new Country("ROU", "Romania"));
        countryList.add(new Country("RSA", "South Africa"));
        countryList.add(new Country("RUS", "Russia"));
        countryList.add(new Country("RWA", "Rwanda"));
        countryList.add(new Country("SAM", "Samoa"));
        countryList.add(new Country("SEN", "Senegal"));
        countryList.add(new Country("SEY", "Seychelles"));
        countryList.add(new Country("SIN", "Singapore"));
        countryList.add(new Country("SKN", "Saint Kitts and Nevis"));
        countryList.add(new Country("SLE", "Sierra Leone"));
        countryList.add(new Country("SLO", "Slovenia"));
        countryList.add(new Country("SMR", "San Marino"));
        countryList.add(new Country("SOL", "Solomon Islands"));
        countryList.add(new Country("SOM", "Somalia"));
        countryList.add(new Country("SRB", "Serbia"));
        countryList.add(new Country("SRI", "Sri Lanka"));
        countryList.add(new Country("STP", "São Tomé and Príncipe"));
        countryList.add(new Country("SUD", "Sudan"));
        countryList.add(new Country("SUI", "Switzerland"));
        countryList.add(new Country("SUR", "Suriname"));
        countryList.add(new Country("SWE", "Sweden"));
        countryList.add(new Country("SWZ", "Swaziland"));
        countryList.add(new Country("SYR", "Syria"));
        countryList.add(new Country("TAN", "Tanzania"));
        countryList.add(new Country("TGA", "Tonga"));
        countryList.add(new Country("THA", "Thailand"));
        countryList.add(new Country("TJK", "Tajikistan"));
        countryList.add(new Country("TKM", "Turkmenistan"));
        countryList.add(new Country("TLS", "Timor-Leste"));
        countryList.add(new Country("TOG", "Togo"));
        countryList.add(new Country("TPE", "Chinese Taipei"));
        countryList.add(new Country("TRI", "Trinidad and Tobago"));
        countryList.add(new Country("TUN", "Tunisia"));
        countryList.add(new Country("TUR", "Turkey"));
        countryList.add(new Country("TUV", "Tuvalu"));
        countryList.add(new Country("UAE", "United Arab Emirates"));
        countryList.add(new Country("UGA", "Uganda"));
        countryList.add(new Country("UKR", "Ukraine"));
        countryList.add(new Country("URU", "Uruguay"));
        countryList.add(new Country("USA", "United States"));
        countryList.add(new Country("UZB", "Uzbekistan"));
        countryList.add(new Country("VAN", "Vanuatu"));
        countryList.add(new Country("VEN", "Venezuela"));
        countryList.add(new Country("VIE", "Vietnam"));
        countryList.add(new Country("VIN", "Saint Vincent and the Grenadines"));
        countryList.add(new Country("YEM", "Yemen"));
        countryList.add(new Country("ZAM", "Zambia"));
        countryList.add(new Country("ZIM", "Zimbabwe"));
        countryList.add(new Country("KOS", "Kosovo"));

        try {
            countryRepository.saveAll(countryList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void roles() {

        List<Role> roleList = new ArrayList<>();

        roleList.add(new Role(RoleTypeEnum.NET_ADMIN, "Spravuje síť"));
        roleList.add(new Role(RoleTypeEnum.GYM_ADMIN, "Spravuje posilovnu a saunu"));
        roleList.add(new Role(RoleTypeEnum.GOD_ADMIN, "Spravuje vše"));
        roleList.add(new Role(RoleTypeEnum.REGISTRAR, "Registruje uživatele"));
        roleList.add(new Role(RoleTypeEnum.CHAIR_MAN, "Předseda"));
        roleList.add(new Role(RoleTypeEnum.MULTI_MEDIA, "Správce multimediální místnosti"));


        try {
            roleRepository.saveAll(roleList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void university() {
        List<University> universityList = new ArrayList<>();


        University CTU = new University(
                "ČVUT",
                "CTU"
        );

        University ICT = new University(
                "VŠCHT",
                "ICT"
        );

        University CU = new University(
                "UK",
                "CU"
        );

        University UE = new University(
                "VŠE",
                "UE"
        );


        University CULS = new University(
                "ČZU",
                "CULS"
        );


        University SUZ = new University(
                "SUZ",
                "SUZ"
        );

        University Other = new University(
                "Jiná",
                "Other"
        );


        universityList.add(CTU);
        universityList.add(ICT);
        universityList.add(CU);
        universityList.add(UE);
        universityList.add(CULS);
        universityList.add(SUZ);
        universityList.add(Other);


        List<Faculty> facultyList = new ArrayList<>();

        facultyList.add(new Faculty("Fakulta architektury", "Faculty of Architecture", CTU));
        facultyList.add(new Faculty("Fakulta biomedicínského inženýrství", "Faculty of Biomedical Engineering", CTU));
        facultyList.add(new Faculty("Fakulta dopravní", "Faculty of Transportation Sciences", CTU));
        facultyList.add(new Faculty("Fakulta elektrotechnická", "Faculty of Electrical Engineering", CTU));
        facultyList.add(new Faculty("Fakulta informačních technologií", "Faculty of Information Technology", CTU));
        facultyList.add(new Faculty("Fakulta jaderná a fyzikálně inženýrská", "Faculty of Nuclear Sciences and Physical Engineering", CTU));
        facultyList.add(new Faculty("Fakulta stavební", "Faculty of Civil Engineering", CTU));
        facultyList.add(new Faculty("Fakulta strojní", "Faculty of Mechanical Engineering", CTU));
        facultyList.add(new Faculty("Masarykův ústav vyšších studií", "Masaryk Institute of Advanced Studies", CTU));


        facultyList.add(new Faculty("Fakulta chemicko-inženýrská", "Faculty of Chemical Engineering", ICT));
        facultyList.add(new Faculty("Fakulta chemické technologie", "Faculty of Chemical Technology", ICT));
        facultyList.add(new Faculty("Fakulta potravinářské a biochemické technologie", "Faculty of Food and Biochemical Technology", ICT));
        facultyList.add(new Faculty("Fakulta technologie ochrany prostředí", "Faculty of Environmental Technology", ICT));

        facultyList.add(new Faculty("1. lékařská fakulta", "1st Faculty of Medicine", CU));
        facultyList.add(new Faculty("2. lékařská fakulta", "2nd Medical School", CU));
        facultyList.add(new Faculty("3. lékařská fakulta", "3rd Faculty of Medicine", CU));
        facultyList.add(new Faculty("Evangelická teologická fakulta", "Protestant Theological Faculty", CU));
        facultyList.add(new Faculty("Fakulta humanitních studií", "Faculty of Humanities", CU));
        facultyList.add(new Faculty("Fakulta sociálních věd", "Faculty of Social Sciences", CU));
        facultyList.add(new Faculty("Fakulta tělesné výchovy a sportu", "Faculty of Physical Education and Sport", CU));
        facultyList.add(new Faculty("Farmaceutická fakulta v Hradci Králové", "Faculty of Pharmacy in Hradec Králové", CU));
        facultyList.add(new Faculty("Filozofická fakulta", "Faculty of Arts", CU));
        facultyList.add(new Faculty("Husitská teologická fakulta", "Hussite Theological Faculty", CU));
        facultyList.add(new Faculty("Katolická teologická fakulta", "Catholic Theological Faculty", CU));
        facultyList.add(new Faculty("Lékařská fakulta v Hradci Králové", "Faculty of Medicine in Hradec Králové", CU));
        facultyList.add(new Faculty("Lékařská fakulta v Plzni", "Faculty of Medicine in Pilsen", CU));
        facultyList.add(new Faculty("Matematicko-fyzikální fakulta", "Faculty of Mathematics and Physics", CU));
        facultyList.add(new Faculty("Pedagogická fakulta", "Faculty of Education", CU));
        facultyList.add(new Faculty("Právnická fakulta", "Faculty of Law", CU));
        facultyList.add(new Faculty("Přírodovědecká fakulta", "Faculty of Science", CU));


        facultyList.add(new Faculty("Fakulta financí a účetnictví", "Faculty of Finance and Accounting", UE));
        facultyList.add(new Faculty("Fakulta informatiky a statistiky", "Faculty of Informatics and Statistics", UE));
        facultyList.add(new Faculty("Fakulta managementu", "Faculty of Management", UE));
        facultyList.add(new Faculty("Fakulta mezinárodních vztahů", "Faculty of International Relations", UE));
        facultyList.add(new Faculty("Fakulta podnikohospodářská", "Faculty of Business Administration", UE));
        facultyList.add(new Faculty("Fárodohospodářská fakulta", "Faculty of Economics", UE));

        facultyList.add(new Faculty("Fakulta agrobiologie, potravinových a přírodních zdrojů", "Faculty of Agrobiology, Food and Natural Resources", CULS));
        facultyList.add(new Faculty("Fakulta lesnická a dřevařská", "Faculty of Forestry, Wildlife and Wood Sciences", CULS));
        facultyList.add(new Faculty("Fakulta životního prostředí", "Faculty of Environmental Science", CULS));
        facultyList.add(new Faculty("Provozně ekonomická fakulta", "Faculty of Economics and Management", CULS));
        facultyList.add(new Faculty("Technická fakulta", "Faculty of Engineeri", CULS));

        facultyList.add(new Faculty("Jiná univerzita", "Other University", Other));
        facultyList.add(new Faculty("Správa účelových zařízení", "Správa účelových zařízení", SUZ));


        try {
            universityRepository.saveAll(universityList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            facultyRepository.saveAll(facultyList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void room() {

        List<Room> roomList = new ArrayList<>();

        for (int i = 1; i < 179; i++) {
            roomList.add(new Room(DormitoryEnum.SINKULE, String.valueOf(i)));
        }
        roomList.add(new Room(DormitoryEnum.SINKULE, "S33"));
        roomList.add(new Room(DormitoryEnum.SINKULE, "S99"));
        roomList.add(new Room(DormitoryEnum.SINKULE, "S132"));


        roomList.add(new Room(DormitoryEnum.DEJVICKA, "001A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "001B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "002A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "002B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "002C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "101"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "102"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "103"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "104A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "104B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "106"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "201A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "201B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "201C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "202A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "202B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "202C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "203A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "203B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "204A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "204B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "204C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "205A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "205B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "301A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "301B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "301C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "302A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "302B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "302C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "303A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "303B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "304A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "304B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "304C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "305A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "305B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "401A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "401B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "401C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "402A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "402B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "402C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "403A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "403B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "404A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "404B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "404C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "405A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "405B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "501A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "501B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "501C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "502A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "502B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "502C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "503A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "503B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "504A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "504B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "504C"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "505A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "505B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "601A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "601B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "602A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "602B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "603A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "603B"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "604A"));
        roomList.add(new Room(DormitoryEnum.DEJVICKA, "604B"));

        try {
            roomRepository.saveAll(roomList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    public void membershipType() {

        List<MembershipType> membershipTypeList = new ArrayList<>();


        membershipTypeList.add(new MembershipType(MembershipTypeEnum.BASIC_MEMBERSHIP, "Členství v klubu Sincoolka. Možnost volit a být volen do Představenstva. Možnost půjčovat si majetek klubu k tomu určený. Připojení do akademické sítě. Možnost využití kolejní tiskárny.", 1000));
        membershipTypeList.add(new MembershipType(MembershipTypeEnum.SPORTS_MEMBERSHIP, "Přístup do posilovny a do sauny. Vyžaduje platné Základní členství.", 500));


        try {
            membershipTypeRepository.saveAll(membershipTypeList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void semester(Member sysMember) {

        List<Semester> semesterTypeList = new ArrayList<>();

        semesterTypeList.add(new Semester(sysMember, 2025, true, LocalDateTime.of(2025, Month.JANUARY, 1, 0, 0), LocalDateTime.of(2026, Month.JANUARY, 1, 0, 0), LocalDateTime.of(2020, Month.JANUARY, 1, 0, 0), LocalDateTime.of(2026, Month.JANUARY, 1, 0, 0)));
        semesterTypeList.add(new Semester(sysMember, 2025, false, LocalDateTime.of(2025, Month.JANUARY, 1, 0, 0), LocalDateTime.of(2026, Month.JANUARY, 1, 0, 0), LocalDateTime.of(2025, Month.JANUARY, 1, 0, 0), LocalDateTime.of(2026, Month.JANUARY, 1, 0, 0)));

        try {
            semesterRepository.saveAll(semesterTypeList);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    public static void main(String[] args) {
        SpringApplication.run(SinisApplication.class, args);
    }

}
