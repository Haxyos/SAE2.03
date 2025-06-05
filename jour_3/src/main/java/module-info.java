module iut.gon.sae2_01.jour_3 {
	requires javafx.graphics;
    requires javafx.fxml;
    requires javafx.controls;
    requires java.net.http;
    requires java.desktop;

    opens app.model.map;

    opens app to javafx.fxml;
    exports app;
    opens iut.gon.sae2_01.jour_3 to javafx.fxml;
    exports iut.gon.sae2_01.jour_3;
}