package iut.gon.sae2_01.jour_3.sup_part;

import java.io.File;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class VueController {
	
	@FXML private Button annuler;
	@FXML private Button valider;
	@FXML private ListView<File> fileListView;
	@FXML private Label selectedFileLabel;

	private final File dossier = new File("src/main/resources/app");

	@FXML
	public void initialize() {
		actualiserListeFichiers();
	}

	private void actualiserListeFichiers() {
	    if (dossier.exists() && dossier.isDirectory()) {
	    	File[] fichiers = dossier.listFiles(File::isFile);
	        ObservableList<File> fichiersList = FXCollections.observableArrayList(fichiers != null ? fichiers : new File[0]);
	        fileListView.setItems(fichiersList);
	    } else {
	        fileListView.setItems(FXCollections.observableArrayList());
	    }
	}

	@FXML
	public void onValider() {
	    File fichier = fileListView.getSelectionModel().getSelectedItem();
	    if (fichier != null) {
	    	String chemin = fichier.getAbsolutePath();
	        selectedFileLabel.setText("Fichier sélectionné :\n" + chemin);
	        System.out.println("Chemin du fichier validé : " + chemin);
	    } else {
	        selectedFileLabel.setText("Aucun fichier sélectionné.");
	    }
	    Stage stage = (Stage) valider.getScene().getWindow();
        stage.close();
	}
	
	@FXML
	public void onAnnuler() {
		Stage stage = (Stage) annuler.getScene().getWindow();
        stage.close();
	}
	
	public Label getSelectedFileLabel() {
		return selectedFileLabel;
	}

}
