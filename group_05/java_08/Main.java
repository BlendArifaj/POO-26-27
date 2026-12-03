package group_05.java_08;

/*
Person -> name, introduce()
Student:Person -> department, introduce()
Professor:Person -> subject, introduce()

                     A
             B              C
        D         E              F

A -> B, D, E, C, F
B -> D, E
C -> F
D, E, F -> _

 */
public class Main {
    public static void introduce(Person person){
        person.introduce();
    }

    public static void main(String[] args){
        Student student = new Student("Arta", "Computer Science");
        student.introduce();

        Professor professor = new Professor("Artan", "OOP");
        professor.introduce();
//        professor = new Person("Filan");
//        professor = new Student()

        Person person = new Person("Filan Fisteku");
        person.introduce();
//        person.setName();
//        person.getName();
        person = new Student("Filan Fisteku", "EAR");
//        person.getDepartment();
        person.introduce();
        Person person2 = new Professor("Filan Fisteku", "KNK");
//        person2.getSubject();
        person2.introduce();

        introduce(student);
        introduce(professor);
        introduce(person);
        introduce(person2);
    }
}

class Person{
    private String name;
    public Person(String name){
        this.name = name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public void introduce(){
        System.out.println("I am " + this.name);
    }
}

class Student extends Person{
    private String department;
    public Student(String name, String department){
        super(name);
        this.department = department;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    public String getDepartment(){
        return this.department;
    }

    @Override
    public void introduce(){
        System.out.println("I am student, my name is " + this.getName() +
                ", and I study in " + this.department
                );
    }
}

class Professor extends Person{
    private String subject;
    public Professor(String name, String subject){
        super(name);
        this.subject = subject;
    }
    public void setSubject(String subject){
        this.subject = subject;
    }
    public String getSubject(){
        return this.subject;
    }

    @Override
    public void introduce(){
        System.out.println("I am professor, my name is " + this.getName() +
                ", and I teach " + this.subject
                );
    }
}

















