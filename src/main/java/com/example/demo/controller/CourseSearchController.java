package com.example.demo.controller;

import com.example.demo.document.CourseDocument;
import com.example.demo.service.CourseSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class CourseSearchController {

    private final CourseSearchService service;

    @Operation(
        summary = "Search courses with filters",
        description = "Search courses using keyword, category, type, age range, price range, start date, sorting, and pagination."
    )
    @GetMapping
    public Map<String, Object> search(

            @Parameter(description = "Keyword search in title or description")
            @RequestParam(required = false) String q,

            @Parameter(description = "Minimum age filter")
            @RequestParam(required = false) Integer minAge,

            @Parameter(description = "Maximum age filter")
            @RequestParam(required = false) Integer maxAge,

            @Parameter(description = "Course category (Math, Science, Art, Coding, Music)")
            @RequestParam(required = false) String category,

            @Parameter(description = "Course type (COURSE, CLUB, ONE_TIME)")
            @RequestParam(required = false) String type,

            @Parameter(description = "Minimum price filter")
            @RequestParam(required = false) Double minPrice,

            @Parameter(description = "Maximum price filter")
            @RequestParam(required = false) Double maxPrice,

            @Parameter(description = "Start date filter (ISO-8601 format, e.g. 2026-03-01T10:00:00Z)")
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            Instant startDate,

            @Parameter(description = "Sorting options: upcoming (default), priceAsc, priceDesc")
            @RequestParam(required = false) String sort,

            @Parameter(description = "Page number (default 0)")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Page size (default 10)")
            @RequestParam(defaultValue = "10") int size
    ) {

        SearchHits<CourseDocument> results = service.searchCourses(
                q,
                minAge,
                maxAge,
                category,
                type,
                minPrice,
                maxPrice,
                startDate,
                sort,
                page,
                size
        );

        Map<String, Object> response = new HashMap<>();
        response.put("total", results.getTotalHits());
        response.put("courses",
                results.getSearchHits()
                        .stream()
                        .map(hit -> hit.getContent())
                        .collect(Collectors.toList())
        );

        return response;
    }
}