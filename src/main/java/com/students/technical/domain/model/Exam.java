package com.students.technical.domain.model;


import java.time.LocalDate;
import java.util.List;


public class
Exam {

    private Long id;
    private String title;
    private String description;
    private LocalDate date;
    private Integer duration;
    private List<Question> questions;

    public Exam (){
    }
    public Exam(Long id, String title, String description,LocalDate date,Integer duration,List<Question> questions){
        this.id=id;
        this.title= title;
        this.description= description;
        this.date =date;
        this.duration=duration;
        this.questions=questions;
    }

    public Long getId() {return id;}
    public String getTitle(){return title;}
    public String getDescription(){return description;}
    public LocalDate getDate(){return date;}
    public Integer getDuration(){return duration;}
    public List<Question> getQuestions(){return questions;}

    public void setId(Long id){
        this.id =id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description){
        this.description=description;
    }
    public void setDate(LocalDate date){
            this.date=date;
    }
    public void setDuration(Integer duration){this.duration=duration;}
    public void setQuestions(List<Question> questions){this.questions=questions;}


}

