module com.villasbank {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;
    
    opens com.villasbank to javafx.fxml;
    opens com.villasbank.controllers to javafx.fxml;
    opens com.villasbank.models to javafx.base;
    exports com.villasbank;
}
