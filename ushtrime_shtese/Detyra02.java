package ushtrime_shtese;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Detyra02 {
    public static void main(String[] args){
        IStudentRepository dbRepository = new DBStudentRepository();
        IStudentRepository fileRepository = new FileStudentRepository();

        StudentiService studentiService1 = new StudentiService(dbRepository);
        StudentiService studentiService2 = new StudentiService(fileRepository);

        Studenti studenti = new Studenti(105, "Filan", "Fisteku");

        try{
            studentiService1.save(studenti);
        }catch (Exception e){

        }

        try{
            studentiService2.save(studenti);
        }catch (Exception e){

        }
    }
}

class Studenti{
    private final int id;
    private String firstName;
    private String lastName;

    public Studenti(int id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String toString(){
        return this.id+"-"+this.firstName+"-"+this.lastName;
    }
}

interface IStudentRepository{
    boolean save(Studenti student);
//    Student getById(int id);
//    Student update(Studenti student);
//    boolean delete(int id);
}

class DBStudentRepository implements IStudentRepository{

    public boolean save(Studenti student){
        boolean created = false;
        try(
                Connection connection = this.getConnection();
                Statement statement = connection.createStatement()
        ){
            String sql = "INSERT INTO student (id, first_name, last_name) VALUES ("+
                    student.getId() +", '"+
                    student.getFirstName() + "', '"+
                    student.getLastName()+"')";

            created = statement.executeUpdate(sql) == 1;

        }catch (SQLException e){
            System.out.println("Exception: " + e.getMessage());
        }

        return created;
    }

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "root";
        return DriverManager.getConnection(url, username, password);
    }
}

class FileStudentRepository implements IStudentRepository{
    private final static String FILE_NAME = "students.txt";

    public boolean save(Studenti student){
        boolean created = false;
        try(FileWriter fw = new FileWriter(FILE_NAME, true)){
            fw.write(student.toString() + "\n");
            created = true;
        }catch (IOException e){
            System.out.println("Exception: " + e.getMessage());
        }
        return created;
    }
}

class StudentiService{
    private final IStudentRepository studentRepository;

    public StudentiService(IStudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public void save(Studenti student) throws Exception{
        if(student.getId() <= 0 ||
                student.getFirstName().isEmpty() ||
                student.getLastName().isEmpty()
        ){
            throw new Exception("Student is not valid!");
        }

        this.studentRepository.save(student);
    }
}

