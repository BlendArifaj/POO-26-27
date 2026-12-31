package java_fx.java_13.main.java.repository;

import java_fx.java_13.main.java.model.Student;

import java.sql.*;
import java.util.ArrayList;

public class StudentRepository {
    // CRUD -> students

    public Student create(Student student){
        try(
                Connection connection = DriverManager.getConnection(""); // TODO: update url
                Statement statement = connection.createStatement();
                ){
            String sql = "INSERT INTO students (first_name, last_name, email) " +
                    "values ('" + student.getFirstName()+ "', '"+
                    student.getLastName()+"', '" + student.getEmail() + "')";

            int result = statement.executeUpdate(sql);

            return student;

        }catch (SQLException sqlException){
            return null;
        }
    }

    public Student getById(int id){
        try(
                Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase"); // TODO: update url
                Statement statement = connection.createStatement();
        ){
            String sql = "SELECT * FROM students where id = " + id;

            ResultSet result = statement.executeQuery(sql);

            if(result.next()){
                int resultId = result.getInt("id");
                String firstName = result.getString("first_name");
                String lastName = result.getString("last_name");
                String email = result.getString("email");

                return new Student(resultId, firstName, lastName, email);
            }

            return null;

        }catch (SQLException sqlException){
            return null;
        }
    }

    public ArrayList<Student> findAll(){
        // logic ...
        return null;
    }

    public Student update(Student student){
        // logic ...
        return null;
    }

    public boolean delete(int id){
        // logic ...
        return false;
    }

}
