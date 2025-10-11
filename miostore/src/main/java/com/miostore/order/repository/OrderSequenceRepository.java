package com.miostore.order.repository;

import com.miostore.order.entity.OrderSequence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface OrderSequenceRepository extends JpaRepository<OrderSequence, LocalDate> {

    @Modifying
    @Query("UPDATE OrderSequence s SET s.currentValue = s.currentValue + 1 WHERE s.seqDate = :date")
    int incrementCounter(LocalDate date);
}
