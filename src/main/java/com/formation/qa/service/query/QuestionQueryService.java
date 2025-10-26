package com.formation.qa.service.query;

import com.formation.qa.domain.Difficulty;
import com.formation.qa.domain.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface QuestionQueryService {
    Question getById(Long id);
    Page<Question> list(Pageable pageable);
    Page<Question> searchByTitle(String q, Pageable pageable);
    Page<Question> byDifficulty(Difficulty d, Pageable pageable);
}
