package iut.gon.sae2_01.jour_3;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

public class MainController implements Initializable{
	@FXML public GestionMondeController gestionMondeController;
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		gestionMondeController.setMainController(this);
		
	}

}
