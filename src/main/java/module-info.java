module org.example.usabilidadaccesibilidad {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires javafx.graphics;

    opens org.example.usabilidadaccesibilidad to javafx.fxml;
    exports org.example.usabilidadaccesibilidad;
}