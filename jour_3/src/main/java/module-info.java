module iut.gon.sae2_01.jour_3 {
	requires javafx.graphics;
    requires javafx.fxml;
    requires javafx.controls;
    requires java.net.http;
    requires java.desktop;
	requires javafx.base;
	requires java.base;

    opens app.model.map;

    opens app to javafx.fxml;
    exports app;
    opens iut.gon.sae2_01.jour_3 to javafx.fxml;
    exports iut.gon.sae2_01.jour_3;
    opens iut.gon.sae2_01.jour_3.controllers to javafx.fxml;
    exports iut.gon.sae2_01.jour_3.controllers;
}