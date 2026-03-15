module org.fiction.chatlanfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens org.fiction.chatlanfx to javafx.fxml;
    exports org.fiction.chatlanfx;
}