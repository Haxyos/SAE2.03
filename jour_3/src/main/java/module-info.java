module iut.gon.sae2_01.jour_3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.net.http;
    requires java.desktop;
	requires javafx.base;
    
    opens iut.gon.sae2_01.jour_3 to javafx.fxml;
    exports iut.gon.sae2_01.jour_3;
    
    opens iut.gon.sae2_01.jour_3.controllers to javafx.fxml;
    exports iut.gon.sae2_01.jour_3.controllers;
}
