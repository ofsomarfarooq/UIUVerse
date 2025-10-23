module org.end.uiuverse {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;
    requires java.desktop; // or org.mindrot.jbcrypt if that's the Maven artifact

    opens org.end.uiuverse to javafx.fxml;
    opens org.end.uiuverse.controllers to javafx.fxml;

    exports org.end.uiuverse;
    exports org.end.uiuverse.controllers;
}