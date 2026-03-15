package com.gooddeeds.demo.deed;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DeedRepository extends JpaRepository<Deed, Long>, JpaSpecificationExecutor<Deed> {
    List<Deed> findByDate(LocalDate date);

    List<Deed> findByTitleContaining(String keyword);

    List<Deed> findByDescriptionContaining(String keyword);

    List<Deed> findByDateBetween(LocalDate startDate, LocalDate endDate);

    List<Deed> findByIsCompleted(boolean isCompleted);

    List<Deed> findByCategory(String category);

    List<Deed> findBySentiment(String sentiment);

    List<Deed> findByPointsBetween(int minPoints, int maxPoints);

}
