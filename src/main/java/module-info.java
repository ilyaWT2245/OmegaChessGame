module com.vsu.cs.cg2025.g12.konchakov_i_v.libmath.greatchessgame {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jdk.jshell;


    opens com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame to javafx.fxml;
    exports com.vsu.cs.oop25.g12.konchakov_i_v.greatchessgame;
}