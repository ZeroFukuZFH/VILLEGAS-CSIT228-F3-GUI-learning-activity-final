module com.example.villegascsit228f3guilearningactivityfinal {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.villegascsit228f3guilearningactivityfinal to javafx.fxml;
    exports com.example.villegascsit228f3guilearningactivityfinal;
}