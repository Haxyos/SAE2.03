package iut.gon.sae2_01.jour_3.sup_part;

import java.io.File;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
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
		fileListView.getSelectionModel().setSelectionMode(javafx.scene.control.SelectionMode.SINGLE);
		
		fileListView.setCellFactory(list -> new ListCell<>() {
	        @Override
	        protected void updateItem(File file, boolean empty) {
	            super.updateItem(file, empty);
	            setText((empty || file == null) ? null : file.getName());
	        }
	    });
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
	        selectedFileLabel.setText(chemin);
	        System.out.println("Chemin du fichier validé : " + chemin);
	    } else {
	        selectedFileLabel.setText(null);
	    }
	    Stage stage = (Stage) valider.getScene().getWindow();
        stage.close();
	}
	
	@FXML
	public void onAnnuler() {
		selectedFileLabel.setText(null);
		Stage stage = (Stage) annuler.getScene().getWindow();
        stage.close();
	}
	
	public Label getSelectedFileLabel() {
		return selectedFileLabel;
	}

}