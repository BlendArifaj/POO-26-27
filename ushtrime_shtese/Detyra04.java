package ushtrime_shtese;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Detyra04 {
    public static void main(String[] args){
        StudentGrade grade1 = new StudentGrade("POO", 10);
        StudentGrade grade2 = new StudentGrade("KNK", 9);

        ArrayList<StudentGrade> grades = new ArrayList<>();
        grades.add(grade1);
        grades.add(grade2);

        Student student = new Student(103, "Sara Berisha", grades);

        StudentService ss = new StudentService();
        ss.create(student);

        Student best = ss.getBest();

    }
}

class Student{
    private int id;
    private String name;
    private ArrayList<StudentGrade> grades;

    public Student(int id, String name, ArrayList<StudentGrade> grades){
        this.id = id;
        this.name = name;
        this.grades = grades;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<StudentGrade> getGrades() {
        return grades;
    }

    public void addGrade(StudentGrade grade){
        this.grades.add(grade);
    }
    public void removeGrade(String subject){
        for(StudentGrade grade : this.grades){
            if(grade.getSubject().equals(subject)){
                this.grades.remove(grade);
                return;
            }
        }
    }

    public void updateGrade(StudentGrade newGrade){
        for(StudentGrade grade : this.grades){
            if(grade.getSubject().equals(newGrade.getSubject())){
                grade.setGrade(newGrade.getGrade());
                return;
            }
        }
    }

    public void updateGrade(String subject, int newGrade){
        StudentGrade grade = new StudentGrade(subject, newGrade);
        this.updateGrade(grade);
    }

    public String toString(){
        // {id}-{student_name};{subject1}-{grade1};{subject2}-{grade2};...;{subjectn}-{graden}
        StringBuilder value = new StringBuilder(this.id+"-"+this.name+';');

        for(StudentGrade grade : this.grades){
//            value += grade.toString();
            value.append(grade.toString());
            if(grade != this.grades.getLast()){
                value.append(";");
            }
        }
        return value.toString();
    }

    public static Student fromString(String line){
        // 103-Sara Berisha;POO-10;KNK-9;Databaza-8;Matematike-10
        // 103-Sara Berisha   POO-10    KNK-9    Databaza-8  Matematike-10
        // 103    Sara Berisha     ...
        String[] values = line.split(";");
        String[] idName = values[0].split("-");
        int id = Integer.parseInt(idName[0]);
        String name = idName[1];

        ArrayList<StudentGrade> grades = new ArrayList<>();
        for(int i = 1; i <values.length; i++){
            grades.add(StudentGrade.fromString(values[i]));
        }

        return new Student(id, name, grades);
    }

    public double getAvgGrade(){
        double sum = 0.0;
        int count = 0;
        for(StudentGrade grade : this.grades){
            if(grade.getGrade() > 5){
                sum += grade.getGrade();
                count++;
            }
        }
        if(count == 0){
            return sum;
        }
        return sum / count;
    }
}

class StudentGrade{
    private String subject;
    private int grade;

    public StudentGrade(String subject, int grade) {
        this.subject = subject;
        this.grade = grade;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String toString(){
        return this.subject+"-"+this.grade;
    }

    public static StudentGrade fromString(String line){
        String[] values = line.split("-");
        int grade = Integer.parseInt(values[1]);
        return new StudentGrade(values[0], grade);
    }
}

class StudentRepository{
    private static final String FILE_NAME = "students.txt";
    public ArrayList<Student> findAll(){
        File file = new File(FILE_NAME);
        ArrayList<Student> students = new ArrayList<>();

        try(Scanner scanner = new Scanner(file)){
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                students.add(
                        Student.fromString(line)
                );
            }
        }catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }

        return students;
    }

    public boolean create(Student student){
         try{
             this.validateStudent(student);
             this.validateGrades(student.getGrades());

             FileWriter fw = new FileWriter(FILE_NAME, true);
             fw.write(student.toString());
             fw.close();

//             try(FileWriter fw = new FileWriter(FILE_NAME, true)){
//                 fw.write(student.toString());
//             }

         }catch (Exception e){
             System.out.println("Exception: " + e.getMessage());
             return false;
         }
        return true;
    }

    private void validateStudent(Student student) throws Exception{
        ArrayList<Student> students = this.findAll();
        for(Student s : students){
            if(s.getId() == student.getId()){
                throw new Exception("Student exists!");
            }
        }
    }
    private void validateGrades(ArrayList<StudentGrade> grades) throws Exception{
        HashSet<String> subjects = new HashSet<>();
        for(StudentGrade grade : grades){
            if(!subjects.add(grade.getSubject())){
                throw new Exception("Duplicate subjects!");
            }

            if(grade.getGrade() < 5 || grade.getGrade() > 10){
                throw new Exception("Grade is not valid!");
            }
        }
    }

    public Student getById(int id){
        ArrayList<Student> students = this.findAll();
        for(Student student : students){
            if(student.getId() == id){
                return student;
            }
        }
        return null;
    }

    public boolean update(Student student){
        ArrayList<Student> students = this.findAll();
        for(int i = 0; i < students.size(); i++){
            if(students.get(i).getId() == student.getId()){
                students.set(i, student);
            }
        }

        try(FileWriter fw = new FileWriter(FILE_NAME)){
            for(Student s : students){
                fw.write(s.toString());
                fw.flush();
            }
        }catch (IOException e){
            return false;
        }

        return true;
    }
}

class StudentService{
    private final StudentRepository studentRepository = new StudentRepository();
    public Student getById(int id){
        return this.studentRepository.getById(id);
    }

    public Student getBest(){
        ArrayList<Student> students = this.studentRepository.findAll();
        Student best = students.get(0);
        for(int i = 1; i < students.size(); i++){
           if(students.get(i).getAvgGrade() > best.getAvgGrade()){
               best = students.get(i);
           }
        }
        return best;
    }

    public Student create(Student student){
        boolean created = this.studentRepository.create(student);
        if(created){
            return student;
        }
        return null;
    }

    public Student updateGrade(Student student, String subject, int newGrade){
        student.updateGrade(subject, newGrade);
        boolean updated = this.studentRepository.update(student);
        if(updated){
            return student;
        }
        return null;
    }
}