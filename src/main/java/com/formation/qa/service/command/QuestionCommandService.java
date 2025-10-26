package com.formation.qa.service.command;

import com.formation.qa.domain.Question;
import com.formation.qa.dto.QuestionDto;

public interface QuestionCommandService {
    Question create(QuestionDto dto);
    Question update(Long id, QuestionDto dto);
    void delete(Long id);
}
