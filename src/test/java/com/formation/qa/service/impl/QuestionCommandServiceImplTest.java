package com.formation.qa.service.impl;

import com.formation.qa.domain.Difficulty;
import com.formation.qa.domain.Question;
import com.formation.qa.dto.QuestionDto;
import com.formation.qa.repository.QuestionRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.ApplicationEventPublisher;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class QuestionCommandServiceImplTest {
    @Test
    void create_publishes_event_and_persists(){
        QuestionRepository repo = mock(QuestionRepository.class);
        ApplicationEventPublisher pub = mock(ApplicationEventPublisher.class);
        var service = new QuestionCommandServiceImpl(repo, pub);


        var dto = QuestionDto.builder().title("Streams").content("Explain map vs flatMap")
                .difficulty(Difficulty.MEDIUM).tags("java,streams").build();


        when(repo.save(any())).thenAnswer(inv -> {
            Question q = inv.getArgument(0);
            q.setId(1L); return q; });


        Question saved = service.create(dto);


        assertThat(saved.getId()).isEqualTo(1L);
        verify(pub, times(1)).publishEvent(any());


        ArgumentCaptor<Question> cap = ArgumentCaptor.forClass(Question.class);
        verify(repo).save(cap.capture());
        assertThat(cap.getValue().getTitle()).isEqualTo("Streams");
    }
}