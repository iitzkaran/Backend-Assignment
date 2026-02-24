package com.example.demo.service;

import com.example.demo.document.CourseDocument;
import com.example.demo.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class CourseSuggestService {

    private final CourseRepository repository;

    public List<String> suggestTitles(String prefix) {

        return StreamSupport.stream(repository.findAll().spliterator(), false)
                .map(CourseDocument::getTitle)
                .filter(title -> title != null &&
                        title.toLowerCase().startsWith(prefix.toLowerCase()))
                .limit(10)
                .toList();
    }
}