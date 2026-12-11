module com.example.photoclubpractise {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.photoclubpractise to javafx.fxml;
    exports com.example.photoclubpractise;
}