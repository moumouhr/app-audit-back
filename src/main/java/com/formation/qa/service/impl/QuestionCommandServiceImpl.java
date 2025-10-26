package com.formation.qa.service.impl;

import com.formation.qa.audit.QuestionCreatedEvent;
import com.formation.qa.domain.Question;
import com.formation.qa.dto.QuestionDto;
import com.formation.qa.dto.factory.QuestionFactory;
import com.formation.qa.repository.QuestionRepository;
import com.formation.qa.service.command.QuestionCommandService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class QuestionCommandServiceImpl implements QuestionCommandService {
    private final QuestionRepository repo;
    private final ApplicationEventPublisher publisher;
    public QuestionCommandServiceImpl(QuestionRepository repo, ApplicationEventPublisher publisher) {
        this.repo = repo; this.publisher = publisher;
    }
    public Question create(QuestionDto dto){
        Question q = repo.save(QuestionFactory.fromDtoForCreate(dto));
        publisher.publishEvent(new QuestionCreatedEvent(this, q.getId(), q.getTitle()));
        return q;
    }
    public Question update(Long id, QuestionDto dto){
        Question q = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Question not found"));
        QuestionFactory.applyUpdate(q, dto);
        return repo.save(q);
    }
    public void delete(Long id){ repo.deleteById(id); }
}
