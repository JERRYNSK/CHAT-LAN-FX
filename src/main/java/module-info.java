module org.fiction.chatlanfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.fiction.chatlanfx to javafx.fxml;
    exports org.fiction.chatlanfx;
}