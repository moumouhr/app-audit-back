package com.formation.qa.service.impl;

import com.formation.qa.domain.Difficulty;
import com.formation.qa.domain.Question;
import com.formation.qa.repository.QuestionRepository;
import com.formation.qa.service.query.QuestionQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class QuestionQueryServiceImpl implements QuestionQueryService {
    private final QuestionRepository repo;
    public QuestionQueryServiceImpl(QuestionRepository repo) { this.repo = repo; }
    public Question getById(Long id){ return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Question not found")); }
    public Page<Question> list(Pageable p){ return repo.findAll(p); }
    public Page<Question> searchByTitle(String q, Pageable p){ return repo.findByTitleContainingIgnoreCase(q, p); }
    public Page<Question> byDifficulty(Difficulty d, Pageable p){ return repo.findByDifficulty(d, p); }
}
