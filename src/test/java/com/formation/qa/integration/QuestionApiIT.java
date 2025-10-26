package com.formation.qa.integration;

import com.formation.qa.QaApplication;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest(classes = QaApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class QuestionApiIT {
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");


    @LocalServerPort
    int port;
    @Autowired
    TestRestTemplate rest;


    @BeforeAll
    static void init(){ System.setProperty("spring.datasource.url", postgres.getJdbcUrl());
        System.setProperty("spring.datasource.username", postgres.getUsername());
        System.setProperty("spring.datasource.password", postgres.getPassword()); }


    @Test
    void create_and_get(){
        String base = "http://localhost:"+port;
        HttpHeaders h = new HttpHeaders(); h.setBasicAuth("admin","admin"); h.setContentType(MediaType.APPLICATION_JSON);
        String payload = "{\"title\":\"Records\",\"content\":\"Explain records\",\"difficulty\":\"EASY\"}";


        ResponseEntity<String> created = rest.exchange(base+"/api/questions", HttpMethod.POST, new HttpEntity<>(payload,h), String.class);
        assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    }
}
