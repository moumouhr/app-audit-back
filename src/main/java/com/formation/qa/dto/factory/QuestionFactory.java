package com.formation.qa.dto.factory;

import com.formation.qa.domain.Question;
import com.formation.qa.dto.QuestionDto;

import java.time.Instant;

public class QuestionFactory {
    public static Question fromDtoForCreate(QuestionDto dto) {
        Question q = new Question();
        q.setTitle(dto.getTitle());
        q.setContent(dto.getContent());
        q.setDifficulty(dto.getDifficulty());
        q.setTags(dto.getTags());
        q.setCreatedAt(Instant.now());
        return q;
    }
    public static void applyUpdate(Question q, QuestionDto dto) {
        q.setTitle(dto.getTitle());
        q.setContent(dto.getContent());
        q.setDifficulty(dto.getDifficulty());
        q.setTags(dto.getTags());
        q.setUpdatedAt(Instant.now());
    }
}
