package com.github.sungyo.money_diary.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Categories category;
    private Integer amount;
    private Date transaction_date;
    private String description;
}
