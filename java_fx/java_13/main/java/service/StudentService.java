package java_fx.java_13.main.java.service;

import java_fx.java_13.main.java.exceptions.StudentValidationException;
import model.Student;
import java_fx.java_13.main.java.repository.StudentRepository;


public class StudentService {
    private final StudentRepository studentRepository =
            new StudentRepository();

    public Student create(Student student) throws StudentValidationException {
        if(student.getFirstName().equals("") || student.getLastName().equals("")){
            throw new StudentValidationException("FirstName or LastName cannot be empty!");
        }

        return this.studentRepository.create(student);
    }
}
