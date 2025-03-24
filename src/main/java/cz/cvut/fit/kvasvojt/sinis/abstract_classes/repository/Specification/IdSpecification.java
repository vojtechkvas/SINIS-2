package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.metamodel.Attribute;
import jakarta.persistence.metamodel.EntityType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;

import java.sql.Timestamp;
import java.text.Normalizer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

public class IdSpecification {

    private static final Logger logger = LoggerFactory.getLogger(IdSpecification.class);


    public static Specification conjunction() {
        Specification spec = Specification.where((root, query, cb) -> cb.conjunction());
        return spec;
    }


    public static Specification getALLFiltered(Map<String, String> filterParams, EntityType<Identifiable> entityType, Specification spec) {


        for (Map.Entry<String, String> entry : filterParams.entrySet()) {
            String attribute = entry.getKey();
            String value = entry.getValue();

            try {
                Attribute<?, ?> attr = entityType.getAttribute(attribute);

                entityType.getSingularAttribute(attribute);

                String normalizedValue = normalizeText(value.toLowerCase());

                spec = spec.and((root, query, cb) -> {

                    Class<?> attrType = attr.getJavaType();
                    Expression<String> column = root.get(attribute);

                    Expression<String> normalizedColumn = column;

                    if (attr.getJavaType() == String.class) {
                        column = cb.lower(root.get(attribute));

                        normalizedColumn = cb.function("unaccent", String.class, column);


                    } else if (attrType == Date.class ||
                            attrType == LocalDate.class ||
                            attrType == LocalDateTime.class ||
                            attrType == Timestamp.class) {
                        // For date/time fields, convert to string first
                        normalizedColumn = cb.function(
                                "to_char",
                                String.class,
                                root.get(attribute),
                                cb.literal("YYYY-MM-DD HH24:MI:SS")
                        );

                    } else if (attrType == Double.class ||
                            attrType == Float.class ||
                            attrType == Integer.class ||
                            attrType == int.class ||
                            attrType == double.class ||
                            attrType == Long.class ||
                            attrType == Short.class) {
                        // Normalize numeric fields
                        normalizedColumn = cb.function(
                                "to_char",  // Convert number to string
                                String.class,
                                root.get(attribute),
                                cb.literal("999999999D99") // PostgreSQL numeric format
                        );

                    } else if (attrType == Boolean.class || attrType == boolean.class) {

                        normalizedColumn = cb.concat(root.get(attribute), cb.literal(""));

                    } else {
                        Expression<String> columnAsString = cb.function(
                                "cast",
                                String.class,
                                root.get(attribute),
                                cb.literal("text")
                        );

                    }
                    return cb.like(normalizedColumn, "%" + normalizedValue + "%");

                });

            } catch (IllegalArgumentException e) {
                // Attribute doesn't exist, skip it
                logger.info(e.getMessage());
            }
        }

        return spec;
    }

    protected static String normalizeText(String input) {
        return Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", ""); // Removes diacritics
    }

}
