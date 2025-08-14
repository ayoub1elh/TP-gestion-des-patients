module ma.enset.gestionpatients {
    requires javafx.fxml;
    requires java.sql;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.controls;


    opens ma.enset.gestionpatients.controller to javafx.fxml;
    opens ma.enset.gestionpatients.entities to javafx.base;
    exports ma.enset.gestionpatients;
}