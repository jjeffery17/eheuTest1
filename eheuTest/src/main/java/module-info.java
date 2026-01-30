module com.example.eheutest {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.eheutest to javafx.fxml;
    exports com.example.eheutest;
}