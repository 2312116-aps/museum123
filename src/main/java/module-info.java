module com.example.museum {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.museum to javafx.fxml;
    exports com.example.museum;
}