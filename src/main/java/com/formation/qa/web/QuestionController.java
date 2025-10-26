package com.formation.qa.web;

import com.formation.qa.domain.Difficulty;
import com.formation.qa.domain.Question;
import com.formation.qa.dto.QuestionDto;
import com.formation.qa.service.command.QuestionCommandService;
import com.formation.qa.service.query.QuestionQueryService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    private final QuestionCommandService cmd;
    private final QuestionQueryService qry;
    public QuestionController(QuestionCommandService cmd, QuestionQueryService qry){
        this.cmd=cmd; this.qry=qry;
    }

    @GetMapping
    public Page<Question> list(Pageable p){ return qry.list(p); }

    @GetMapping("/search")
    public Page<Question> search(@RequestParam String q, Pageable p){
        return qry.searchByTitle(q, p);
    }

    @GetMapping("/difficulty/{d}")
    public Page<Question> byDifficulty(@PathVariable Difficulty d, Pageable p){
        return qry.byDifficulty(d, p);
    }

    @GetMapping("/{id}") public Question get(@PathVariable Long id){
        return qry.getById(id);
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Question create(@RequestBody @Valid QuestionDto dto){
        return cmd.create(dto);
    }

    @PutMapping("/{id}")
    public Question update(@PathVariable Long id, @RequestBody @Valid QuestionDto dto){
        return cmd.update(id, dto);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){ cmd.delete(id); }
}