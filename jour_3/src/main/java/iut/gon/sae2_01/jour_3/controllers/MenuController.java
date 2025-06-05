package iut.gon.sae2_01.jour_3.controllers;

import java.io.File;
import java.io.IOException;

import app.Main;
import app.controller.Game;
import app.model.entity.Player;
import app.model.map.World;
import app.model.parser.WorldIO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class MenuController {
	
	@FXML private Button bouttonLoadWorld;
	@FXML private Button bouttonSaveWorld;
	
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
	 * Initializes the controller after its root element has been completely processed.
	 * This method sets the initial state of the loading flag to false and attaches event handlers
	 * to the load and save buttons. When the load button is clicked, it triggers the loadWorld() method,
	 * and when the save button is clicked, it triggers the saveWorld() method. Any IOException
	 * thrown during these operations is caught and its stack trace is printed.
	 */
	@FXML
	public void initialize() {
	    bouttonLoadWorld.setOnAction(event -> {
	        try {
	            loadWorld();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    });

	    bouttonSaveWorld.setOnAction(event -> {
	        try {
	            saveWorld();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    });
	}
	
	/**
	 * Loads a world by opening a new window displaying a list of files.
	 * If Dijkstra is active or a world is already loading, the method returns immediately.
	 * It sets the loading state, opens the file selection window,
	 * then attempts to load the selected world, player and game.
	 * 
	 * @throws IOException if loading the FXML file or resources fails
	 */
	public void loadWorld() throws IOException {
		isLoadingWorld(false);
		
		FXMLLoader vueLoader = new FXMLLoader(getClass().getResource("vue.fxml"));
        Parent vueRoot = vueLoader.load();
        VueController vueController = vueLoader.getController();

        Stage vueFenetre = new Stage();
        vueFenetre.setTitle("Liste des fichiers");
        vueFenetre.setScene(new Scene(vueRoot));
        vueFenetre.show();
        
        String texte = vueController.getSelectedFileLabel().getText();
        if (texte != null) {
            World world = WorldIO.loadWorld(Main.class.getResourceAsStream(texte));
            Player player = new Player(100,100,20,20, 100);
            Game game = new Game(world, player);
        }
	}

	/**
	 * Saves the current world to a JSON file selected by the user via a FileChooser dialog.
	 * The dialog is preconfigured to save JSON files under the 'app' resource folder,
	 * with a default filename based on the current world name.
	 * If Dijkstra is active or a world is currently loading, the method returns immediately.
	 * 
	 * @throws IOException if an error occurs during saving the world
	 */
	public void saveWorld() throws IOException {
		isLoadingWorld(true);
		FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Enregistrer le monde");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Fichiers JSON", "*.json")
        );
        
        fileChooser.setInitialDirectory(new File("src/main/resources/app"));
        fileChooser.setInitialFileName(mainController.worldActuel.getName() + ".json"); 
        File file = fileChooser.showOpenDialog((Stage) bouttonSaveWorld.getScene().getWindow());
        
        if (file != null) {
        	WorldIO.saveWorld(mainController.worldActuel,file);
        }
    }
	
	/**
	 * Checks if a world is currently being loaded.
	 * 
	 * @return true if a world is loading, false otherwise
	 */
	public void isLoadingWorld(boolean o) {
		while (mainController.djikstraEnCours() || mainController.generationEnCours() || o) {
			desactiverBouton();
		}
		activerBouton();
	}
	
	/**
	 * Enables the world load and save buttons.
	 * <p>
	 * This method activates the related UI buttons, allowing the user
	 * to load or save a world.
	 */
	private void activerBouton() {
		bouttonLoadWorld.setDisable(false);
		bouttonSaveWorld.setDisable(false);
	}
	
	/**
	 * Disables the world load and save buttons.
	 * <p>
	 * This method deactivates the related UI buttons to prevent
	 * the user from loading or saving a world during restricted operations.
	 */
	private void desactiverBouton() {
		bouttonLoadWorld.setDisable(true);
		bouttonSaveWorld.setDisable(true);
	}

}