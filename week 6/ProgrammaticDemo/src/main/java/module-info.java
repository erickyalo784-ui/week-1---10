module com.example.programmaticdemo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    
    opens com.example.programmaticdemo to javafx.fxml;
    exports com.example.programmaticdemo;
}
