package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Country;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.CountryRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyEntityNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CountryService extends AbstractService<Country> {
    private final CountryRepository countryRepository;

    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    protected JpaRepository<Country, Long> getRepository() {
        return this.countryRepository;
    }

    public Country getByCountryShort(String shortName) {
        return countryRepository.findByCountryShort(shortName)
                .orElseThrow(() -> new MyEntityNotFoundException("Short country not found: " + shortName));
    }

    public Iterable<Country> getAllSorted() {
        return countryRepository.findAllSorted();
    }
}
