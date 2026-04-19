package com.github.sungyo.money_diary.controller;

import com.github.sungyo.money_diary.service.KakeiboService;
import com.github.sungyo.money_diary.type.Kakeibo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class KakeiboController {

    private final KakeiboService kakeiboService;
    @GetMapping(value = "", produces = "application/json; charset=UTF-8")
    public List<Kakeibo> getAll() {
        return kakeiboService.getKakeibo();
    }
}