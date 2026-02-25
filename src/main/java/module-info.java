module sn.sadikh.gestion_panier {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.persistence;
    requires static lombok;

    requires org.hibernate.orm.core;
    requires java.sql;
    opens sn.sadikh.gestion_panier.controller to javafx.fxml;

    requires javafx.base;
    opens sn.sadikh.gestion_panier.view to javafx.fxml;

    // Autorise Hibernate à accéder aux entités [cite: 4, 7]
    opens sn.sadikh.gestion_panier.model to org.hibernate.orm.core, javafx.base;

    opens sn.sadikh.gestion_panier to javafx.fxml;
    exports sn.sadikh.gestion_panier;
}