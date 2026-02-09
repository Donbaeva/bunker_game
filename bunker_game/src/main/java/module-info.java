module com.bunker_game {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.bunker_game to javafx.fxml;
    exports com.bunker_game;
}
