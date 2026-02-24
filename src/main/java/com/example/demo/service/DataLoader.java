package com.example.demo.service;

import com.example.demo.document.CourseDocument;
import com.example.demo.repository.CourseRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.data.elasticsearch.core.suggest.Completion;

import java.io.InputStream;
import java.util.List;
import org.springframework.data.elasticsearch.core.suggest.Completion;

@Component
@RequiredArgsConstructor
public class DataLoader {

    private final CourseRepository repository;
    private final ObjectMapper objectMapper;

    @PostConstruct
    public void loadData() {
        try {

            repository.deleteAll(); // clear old data

            ClassPathResource resource = new ClassPathResource("sample-courses.json");
            InputStream inputStream = resource.getInputStream();

            List<CourseDocument> courses =
                    objectMapper.readValue(inputStream,
                            new TypeReference<List<CourseDocument>>() {});

            // ⭐ ADD THIS BLOCK FOR AUTOCOMPLETE
            courses.forEach(course ->
                    course.setSuggest(new Completion(new String[]{course.getTitle()}))
            );

            repository.saveAll(courses);

            System.out.println("Loaded " + courses.size() + " courses from JSON.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}