module ProjectAI {
    requires javafx.controls;
    requires javafx.fxml;

    opens controller to javafx.fxml;
    opens main to javafx.fxml;

    exports main;
    opens trash to javafx.fxml;
    exports trash;                     // cho JavaFX Launcher khởi tạo Main

}
