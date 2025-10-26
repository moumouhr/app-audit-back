package com.formation.qa.audit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AuditEventListener {
    private static final Logger log = LoggerFactory.getLogger(AuditEventListener.class);
    @EventListener
    public void onCreated(QuestionCreatedEvent e){
        log.info("[AUDIT] Question created id={} title={}", e.getId(), e.getTitle());
    }
}
