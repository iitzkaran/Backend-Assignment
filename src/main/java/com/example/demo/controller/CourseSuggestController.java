package com.example.demo.controller;

import com.example.demo.service.CourseSuggestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search/suggest")
@RequiredArgsConstructor
public class CourseSuggestController {

    private final CourseSuggestService service;

    @GetMapping
    public List<String> suggest(@RequestParam String q) {
        return service.suggestTitles(q);
    }
}