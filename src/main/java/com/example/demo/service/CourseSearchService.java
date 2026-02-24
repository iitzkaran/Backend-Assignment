package com.example.demo.service;

import com.example.demo.document.CourseDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class CourseSearchService {

    private final ElasticsearchOperations elasticsearchOperations;

    public SearchHits<CourseDocument> searchCourses(
            String keyword,
            Integer minAge,
            Integer maxAge,
            String category,
            String type,
            Double minPrice,
            Double maxPrice,
            Instant startDate,
            String sort,
            int page,
            int size
    ) {

        Criteria criteria = new Criteria();

        // 🔎 Full-text search
        if (keyword != null && !keyword.isBlank()) {
            criteria = criteria.and(
                    new Criteria("title").matches(keyword)
                            .or(new Criteria("description").matches(keyword))
            );
        }

        // 📂 Category filter
        if (category != null && !category.isBlank()) {
            criteria = criteria.and(new Criteria("category").is(category));
        }

        // 🏷 Type filter
        if (type != null && !type.isBlank()) {
            criteria = criteria.and(new Criteria("type").is(type));
        }

        // 👶 Age range filter
        if (minAge != null) {
            criteria = criteria.and(new Criteria("minAge").greaterThanEqual(minAge));
        }
        if (maxAge != null) {
            criteria = criteria.and(new Criteria("maxAge").lessThanEqual(maxAge));
        }

        // 💰 Price range filter
        if (minPrice != null) {
            criteria = criteria.and(new Criteria("price").greaterThanEqual(minPrice));
        }
        if (maxPrice != null) {
            criteria = criteria.and(new Criteria("price").lessThanEqual(maxPrice));
        }

        // 📅 Date filter
        if (startDate != null) {
            criteria = criteria.and(
                    new Criteria("nextSessionDate").greaterThanEqual(startDate)
            );
        }

        CriteriaQuery query = new CriteriaQuery(criteria);
        query.setPageable(PageRequest.of(page, size));

        // ⭐ Sorting logic (assignment requirement)

        if (sort == null || sort.equalsIgnoreCase("upcoming")) {
            // Default sort → soonest upcoming session first
            query.addSort(Sort.by(Sort.Direction.ASC, "nextSessionDate"));
        }
        else if (sort.equalsIgnoreCase("priceAsc")) {
            query.addSort(Sort.by(Sort.Direction.ASC, "price"));
        }
        else if (sort.equalsIgnoreCase("priceDesc")) {
            query.addSort(Sort.by(Sort.Direction.DESC, "price"));
        }

        return elasticsearchOperations.search(query, CourseDocument.class);
    }
}