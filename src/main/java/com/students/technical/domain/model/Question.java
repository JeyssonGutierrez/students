package com.students.technical.domain.model;



public class Question {

    private Long id;
    private String question;
    private String answerA;
    private String answerB;
    private String answerC;
    private String answerD;
    private String correctAnswer;
    private String studentAnswer;
    private boolean isCorrect;

    public Question(){
    }

    public Question(Long id,String question,String answerA,
                    String answerB,String answerC,String answerD,
                    String correctAnswer,String studentAnswer,boolean isCorrect){
        this.id=id;
        this.question=question;
        this.answerA=answerA;
        this.answerB=answerB;
        this.answerC=answerC;
        this.answerD=answerD;
        this.correctAnswer=correctAnswer;
        this.studentAnswer=studentAnswer;
        this.isCorrect=isCorrect;
    }

    public Long getId(){return id;}
    public String getQuestion(){return question;}
    public String getAnswerA(){return answerA;}
    public String getAnswerB(){return answerB;}
    public String getAnswerC(){return answerC;}
    public String getAnswerD(){return answerD;}
    public String getCorrectAnswer(){return correctAnswer;}
    public String getStudentAnswer(){return studentAnswer;}
    public boolean getIsCorrect(){return isCorrect;}

    public void setId(Long id){this.id=id;}
    public void setQuestion(String question){this.question=question;}
    public void setAnswerA(String answerA){this.answerA=answerA;}
    public void setAnswerB(String answerB){this.answerB=answerB;}
    public void setAnswerC(String answerC){this.answerC=answerC;}
    public void setAnswerD(String answerD){this.answerD=answerD;}
    public void setCorrectAnswer(String correctAnswer){this.correctAnswer=correctAnswer;}
    public void setStudentAnswer(String studentAnswer){this.studentAnswer=studentAnswer;}
    public void setIsCorrect(boolean isCorrect){this.isCorrect=isCorrect;}
}
