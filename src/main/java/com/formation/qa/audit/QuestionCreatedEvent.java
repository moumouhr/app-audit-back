package com.formation.qa.audit;

import org.springframework.context.ApplicationEvent;

public class QuestionCreatedEvent extends ApplicationEvent {
    private final Long id; private final String title;
    public QuestionCreatedEvent(Object source, Long id, String title){
        super(source); this.id=id; this.title=title;
    }
    public Long getId(){return id;} public String getTitle(){return title;}
}
