module lk.ijse.education.sample01 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens lk.ijse.education.sample01 to javafx.fxml;
    opens lk.ijse.education.sample01.controller to javafx.fxml;
    exports lk.ijse.education.sample01;
}
