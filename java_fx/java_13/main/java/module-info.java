module com.example.poostudentmanagment {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.poostudentmanagment to javafx.fxml;
    exports com.example.poostudentmanagment;
}