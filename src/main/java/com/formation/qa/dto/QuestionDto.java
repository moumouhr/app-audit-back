package com.formation.qa.dto;

import com.formation.qa.domain.Difficulty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDto {
    private Long id;
    @NotBlank
    @Size(max = 200)
    private String title;
    @NotBlank
    private String content;
    @NotNull
    private Difficulty difficulty;
    @Size(max = 1000)
    private String tags;


    private QuestionDto(Builder b) {
        this.id = b.id;
        this.title = b.title;
        this.content = b.content;
        this.difficulty = b.difficulty;
        this.tags = b.tags;
    }
    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String title; private String content; private Difficulty difficulty; private String tags;
        public Builder id(Long id){this.id=id; return this;}
        public Builder title(String t){this.title=t; return this;}
        public Builder content(String c){this.content=c; return this;}
        public Builder difficulty(Difficulty d){this.difficulty=d; return this;}
        public Builder tags(String t){this.tags=t; return this;}
        public QuestionDto build(){return new QuestionDto(this);}
    }
}
