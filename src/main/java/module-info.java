module com.example.palaq {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.palaq to javafx.fxml;
    exports com.example.palaq;
}