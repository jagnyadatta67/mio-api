package com.miostore.order.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "order_sequence")
@Getter
@Setter
public class OrderSequence {

    @Id
    private LocalDate seqDate;

    @Column(nullable = false)
    private Integer currentValue;
}
