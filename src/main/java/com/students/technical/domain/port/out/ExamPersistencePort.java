package com.students.technical.domain.port.out;

import com.students.technical.domain.model.Exam;

import java.util.List;

public interface ExamPersistencePort {

    public Exam saveExam(Exam exam);

    public List<Exam> findAllExam();
}
