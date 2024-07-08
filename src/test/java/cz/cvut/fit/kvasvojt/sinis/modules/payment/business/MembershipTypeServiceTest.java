package cz.cvut.fit.kvasvojt.sinis.modules.payment.business;

import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.MembershipTypeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MembershipTypeServiceTest {

    private static final int BASIC_MEMBERSHIP_PRICE = 1000;
    private static final int SPORTS_MEMBERSHIP_PRICE = 500;
    @Mock
    private MembershipTypeRepository membershipTypeRepository;
    @InjectMocks
    private MembershipTypeService membershipTypeService;
    private Member member;
    private Semester semester;

    @BeforeEach
    public void setUp() {
        member = new Member();
        semester = new Semester();

        MembershipType basicMembership = new MembershipType();
        basicMembership.setMembershipType(MembershipTypeEnum.BASIC_MEMBERSHIP);
        basicMembership.setPrice(BASIC_MEMBERSHIP_PRICE);

        MembershipType sportsMembership = new MembershipType();
        sportsMembership.setMembershipType(MembershipTypeEnum.SPORTS_MEMBERSHIP);
        sportsMembership.setPrice(SPORTS_MEMBERSHIP_PRICE);

        when(membershipTypeRepository.findByMembershipType(MembershipTypeEnum.BASIC_MEMBERSHIP))
                .thenReturn(Optional.of(basicMembership));

        lenient().when(membershipTypeRepository.findByMembershipType(MembershipTypeEnum.SPORTS_MEMBERSHIP))
                .thenReturn(Optional.of(sportsMembership));

        when(membershipTypeRepository.findActiveMembershipTypes(member, semester))
                .thenReturn(Collections.emptyList());
    }


    @Test
    public void testGetMembershipTypesBySumWithoutPreOwned() {
        int sum = 1500;

        List<MembershipType> result = membershipTypeService.getMembershipTypesBySum(sum, member, semester);

        assertEquals(2, result.size());
        assertEquals(MembershipTypeEnum.BASIC_MEMBERSHIP, result.get(0).getMembershipType());
        assertEquals(MembershipTypeEnum.SPORTS_MEMBERSHIP, result.get(1).getMembershipType());
    }


    @Test
    public void testGetMembershipTypesBySumWithAlreadyOwnedBasicMembership() {
        int sum = 500;

        when(membershipTypeRepository.findActiveMembershipTypes(member, semester))
                .thenReturn(Collections.singletonList(MembershipTypeEnum.BASIC_MEMBERSHIP));

        List<MembershipType> result = membershipTypeService.getMembershipTypesBySum(sum, member, semester);

        assertEquals(1, result.size());
        assertEquals(MembershipTypeEnum.SPORTS_MEMBERSHIP, result.getFirst().getMembershipType());
    }

    @Test
    public void testGetMembershipTypesBySumOnlyBasic() {
        int sum = 1000;

        List<MembershipType> result = membershipTypeService.getMembershipTypesBySum(sum, member, semester);

        assertEquals(1, result.size());
        assertEquals(MembershipTypeEnum.BASIC_MEMBERSHIP, result.getFirst().getMembershipType());
    }


    @ParameterizedTest
    @ValueSource(ints =
            {
                    0,
                    1,
                    -BASIC_MEMBERSHIP_PRICE,
                    BASIC_MEMBERSHIP_PRICE - 1,
                    BASIC_MEMBERSHIP_PRICE + 1,
                    BASIC_MEMBERSHIP_PRICE + SPORTS_MEMBERSHIP_PRICE - 1,
                    BASIC_MEMBERSHIP_PRICE + SPORTS_MEMBERSHIP_PRICE + 1,
                    SPORTS_MEMBERSHIP_PRICE
            }
    )

    public void testGetMembershipTypesBySumMappingFail(int sum) {

        List<MembershipType> result = membershipTypeService.getMembershipTypesBySum(sum, member, semester);

        assertEquals(0, result.size());
    }

}
