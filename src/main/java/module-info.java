module org.tookaystewie.base_conversion {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.tookaystewie.base_conversion to javafx.fxml;
    exports org.tookaystewie.base_conversion;
}