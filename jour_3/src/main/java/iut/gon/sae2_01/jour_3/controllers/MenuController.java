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
	
	private boolean loadWorld;
	
	@FXML private Button bouttonLoadWorld;
	@FXML private Button bouttonSaveWorld;
	
	/**
	 * Initializes the controller after its root element has been completely processed.
	 * This method sets the initial state of the loading flag to false and attaches event handlers
	 * to the load and save buttons. When the load button is clicked, it triggers the loadWorld() method,
	 * and when the save button is clicked, it triggers the saveWorld() method. Any IOException
	 * thrown during these operations is caught and its stack trace is printed.
	 */
	@FXML
	public void initialize() {
	    loadWorld = false;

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
		if (gaucheMenuController.isDijkstraActive() && isLoadingWorld()) {
			return;
		}
		setIsLoadingWorld(true);
		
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
		setIsLoadingWorld(false);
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
		if (gaucheMenuController.isDijkstraActive() && isLoadingWorld()) {
			return;
		}
		FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Enregistrer le monde");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Fichiers JSON", "*.json")
        );
        
        fileChooser.setInitialDirectory(new File("src/main/resources/app"));
        fileChooser.setInitialFileName(droiteMenuController.getNameWorld() + ".json"); 
        File file = fileChooser.showOpenDialog((Stage) bouttonSaveWorld.getScene().getWindow());
        
        if (file != null) {
        	WorldIO.saveWorld(MainController.worldActuelProperty(),file);
        }
    }
	
	/**
	 * Checks if a world is currently being loaded.
	 * 
	 * @return true if a world is loading, false otherwise
	 */
	public boolean isLoadingWorld() {
		return loadWorld;
	}
	
	/**
	 * Sets the loading state of the world.
	 * 
	 * @param loadWorld true to indicate the world is loading, false otherwise
	 */
	private void setIsLoadingWorld(boolean loadWorld) {
		this.loadWorld = loadWorld;
	}

}