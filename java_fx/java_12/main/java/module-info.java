module com.example.poojavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.poojavafx to javafx.fxml;
    exports com.example.poojavafx;
}