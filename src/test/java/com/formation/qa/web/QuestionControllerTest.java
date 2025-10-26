package com.formation.qa.web;

import com.formation.qa.domain.Difficulty;
import com.formation.qa.domain.Question;
import com.formation.qa.service.command.QuestionCommandService;
import com.formation.qa.service.query.QuestionQueryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = QuestionController.class)
@AutoConfigureMockMvc(addFilters = false)
class QuestionControllerTest {
    @Autowired
    MockMvc mvc;
    @MockBean
    QuestionCommandService cmd;
    @MockBean
    QuestionQueryService qry;


    @Test
    void list_returns_page() throws Exception {
        var q = new Question(); q.setId(1L); q.setTitle("GC"); q.setContent("Explain G1"); q.setDifficulty(Difficulty.HARD);
        when(qry.list(PageRequest.of(0,20))).thenReturn(new PageImpl<>(List.of(q)));


        mvc.perform(get("/api/questions").param("page","0").param("size","20"))
                .andExpect(status().isOk());
    }

    @Test
    void create_valid_returns_201() throws Exception {
        String body = "{\n \"title\": \"JVM\",\n \"content\": \"Explain JVM memory\",\n \"difficulty\": \"EASY\"\n}";
        mvc.perform(post("/api/questions").contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isCreated());
    }
}