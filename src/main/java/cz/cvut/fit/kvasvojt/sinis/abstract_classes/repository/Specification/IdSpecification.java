package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification;

import org.springframework.data.jpa.domain.Specification;

public class IdSpecification {

    public static Specification conjunction() {

        Specification spec = Specification.where((root, query, cb) -> cb.conjunction());


        return spec;

    }

}
