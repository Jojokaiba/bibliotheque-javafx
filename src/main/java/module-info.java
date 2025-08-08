module com.biblio.javafxcrud {
    requires javafx.controls;
    requires javafx.fxml;
//    requires java.base;
    requires java.sql;
    
    opens com.biblio.javafxcrud to javafx.fxml;
    exports com.biblio.javafxcrud;
    exports com.biblio.javafxcrud.data;
    exports com.biblio.javafxcrud.model;
}
