package com.students.technical.domain.port.in;

import com.students.technical.domain.model.Exam;

import java.util.List;

public interface ExamServicePort {

    public Exam createExam(Exam exam);

    public List<Exam> getAllExams();
}
