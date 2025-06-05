package iut.gon.sae2_01.jour_3.controllers;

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
	
	private MainController mainController;
	
	/**
	 * Sets the reference to the main controller.
	 * <p>
	 * This method allows the sub-controller to access shared properties 
	 * and methods provided by the {@code MainController}, enabling 
	 * communication and coordination between different parts of the UI.
	 *
	 * @param mainController the main controller instance to link with
	 */
	public void setMainController(MainController mainController) {
	    this.mainController = mainController;
	}

	/**
	 * Initializes the controller after the root element has been completely processed.
	 * Sets up the file list view with single selection mode and defines
	 * a custom cell factory to display only file names instead of full paths.
	 */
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

	/**
	 * Refreshes the file list by reading all files from the target directory.
	 * If the directory exists and is valid, the list is populated with the files,
	 * otherwise it is cleared.
	 */
	private void actualiserListeFichiers() {
	    if (dossier.exists() && dossier.isDirectory()) {
	    	File[] fichiers = dossier.listFiles(File::isFile);
	        ObservableList<File> fichiersList = FXCollections.observableArrayList(fichiers != null ? fichiers : new File[0]);
	        fileListView.setItems(fichiersList);
	    } else {
	        fileListView.setItems(FXCollections.observableArrayList());
	    }
	}

	/**
	 * Handles the action when the "Valider" button is pressed.
	 * Retrieves the selected file from the list and updates the label with
	 * the absolute path of the file. Also prints the validated file path.
	 * If no file is selected, the label is cleared.
	 * Finally, closes the current window.
	 */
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
	
	/**
	 * Handles the action when the "Annuler" button is pressed.
	 * Clears the selected file label and closes the current window.
	 */
	@FXML
	public void onAnnuler() {
		selectedFileLabel.setText(null);
		Stage stage = (Stage) annuler.getScene().getWindow();
        stage.close();
	}
	
	/**
	 * Provides access to the label that displays the selected file path.
	 * 
	 * @return the Label used to display the selected file path
	 */
	public Label getSelectedFileLabel() {
		return selectedFileLabel;
	}

}