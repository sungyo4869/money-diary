package com.github.sungyo.money_diary.service;

import com.github.sungyo.money_diary.entity.Transactions;
import com.github.sungyo.money_diary.repository.TransactionRepository;
import com.github.sungyo.money_diary.type.Kakeibo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KakeiboService {
    private final TransactionRepository transactionRepository;

    public List<Kakeibo> getKakeibo() {
        List<Transactions> transactions = transactionRepository.findAll();

        return transactions.stream()
                .map(t -> new Kakeibo(
                        t.getId(),
                        t.getCategory().getName(),
                        t.getCategory().getCategoryType(),
                        t.getAmount(),
                        t.getTransaction_date(),
                        t.getDescription()
                ))
                .toList();
    }
}
