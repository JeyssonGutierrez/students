package com.students.technical.domain.usecase;

import com.students.technical.domain.exceptions.ExistingField;
import com.students.technical.domain.exceptions.FieldsRequired;

import com.students.technical.domain.model.Exam;
import com.students.technical.domain.model.Question;
import com.students.technical.domain.port.in.ExamServicePort;

import com.students.technical.domain.port.out.ExamPersistencePort;
import org.aspectj.weaver.ast.Var;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExamUseCase implements ExamServicePort {



    private final ExamPersistencePort examPersistencePort;

    private static final Logger logger = LoggerFactory.getLogger(com.students.technical.domain.usecase.ExamUseCase.class);

    public ExamUseCase(ExamPersistencePort examPersistencePort){
        this.examPersistencePort=examPersistencePort;
    }

    @Override
    public Exam createExam(Exam exam) {
        logger.info("Iniciando creación del examen");
        String title  = exam.getTitle();
        String description = exam.getDescription();
        LocalDate date = exam.getDate();
        List<Question> questions = exam.getQuestions();

        validateField(title);
        validateField(description);


        List<Exam> examList = examPersistencePort.findAllExam();

        for (Exam examExisting: examList){
            String titleExisting = examExisting.getTitle();
            if (titleExisting.equalsIgnoreCase(title)){
                logger.warn("El titulo del examen ya existe!");
                throw  new ExistingField();
            }

        }
        logger.info("Guardando el examen con título: {}", title );

        return examPersistencePort.saveExam(exam);
    }

    @Override
    public List<Exam> getAllExams() {
        return examPersistencePort.findAllExam();
    }

    public boolean validateField(String field){
        return field != null && !field.trim().isBlank();
    }
}
