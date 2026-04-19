package com.github.sungyo.money_diary.type;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class Kakeibo {
    private long transaction_id;
    private String name;
    private CategoryType categoryType;
    private Integer amount;
    private Date transaction_date;
    private String description;
}
