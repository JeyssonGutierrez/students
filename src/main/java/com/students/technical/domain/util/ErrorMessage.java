package com.students.technical.domain.util;

public enum ErrorMessage {

    FIELDS_REQUIRED("El titulo del examen es requerido!"),
    EXISTING_FIELD("El titulo del examen ya existe!");


    private final String message;

    ErrorMessage(String message){
        this.message =message;
    }

    public String getMessage(){
        return message;
    }
}
