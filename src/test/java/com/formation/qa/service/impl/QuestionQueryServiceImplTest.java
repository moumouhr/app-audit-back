package com.formation.qa.service.impl;

import com.formation.qa.repository.QuestionRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class QuestionQueryServiceImplTest {
    QuestionRepository repo = mock(QuestionRepository.class);
    QuestionQueryServiceImpl service = new QuestionQueryServiceImpl(repo);

    @Test
    void testGetById_notFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> service.getById(1L));
    }
}