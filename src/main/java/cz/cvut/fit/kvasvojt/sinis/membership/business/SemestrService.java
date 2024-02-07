package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Semestr;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.SemestrRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;


@Service
public class SemestrService extends CrudServiceImpl<Semestr> {
    private final SemestrRepository semestrRepository;

    public SemestrService(SemestrRepository semestrRepository) {
        this.semestrRepository = semestrRepository;
    }

    @Override
    protected JpaRepository<Semestr, Long> getRepository() {
        return this.semestrRepository;
    }

}
