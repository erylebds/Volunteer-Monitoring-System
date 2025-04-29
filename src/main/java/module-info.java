module com.example.teambangan {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.teambangan to javafx.fxml;
    exports com.example.teambangan;
    exports com.example.teambangan.Controllers;
    opens com.example.teambangan.Controllers to javafx.fxml;
    exports com.example.teambangan.Views;
    opens com.example.teambangan.Views to javafx.fxml;
    exports com.example.teambangan.Model;
    opens com.example.teambangan.Model to javafx.fxml;
}