package com.formation.qa.repository;

import com.formation.qa.domain.Difficulty;
import com.formation.qa.domain.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    Page<Question> findByDifficulty(Difficulty difficulty, Pageable pageable);
    Page<Question> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
