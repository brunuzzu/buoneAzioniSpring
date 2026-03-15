package com.gooddeeds.demo.deed;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

public class DeedSpecification {

    public static Specification<Deed> filter(
            String title,
            String description,
            LocalDate dateTo,
            LocalDate dateFrom,
            Boolean isCompleted) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (title != null) {
                predicates.add(criteriaBuilder.like(root.get("title"), "%" + title + "%"));
            }
            if (description != null) {
                predicates.add(criteriaBuilder.like(root.get("description"), "%" + description + "%"));
            }
            if (dateFrom != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("date"), dateFrom));
            }
            if (dateTo != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("date"), dateTo));
            }
            if (isCompleted != null) {
                predicates.add(criteriaBuilder.equal(root.get("isCompleted"), isCompleted));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

    }
}
