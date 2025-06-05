package iut.gon.sae2_01.jour_3.sup_part;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javafx.event.ActionEvent;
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
	
	public void loadWorld() {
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
            World world = WorldIO.loadWorld(Main.class.getResourceAsStream(text));
            Player player = new Player(100,100,20,20, 100);
            Game game = new Game(world, player);
        }
		setIsLoadingWorld(false);
	}

	public void saveWorld() {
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
        	worldIO.saveWorld(MainController.world,file);
        }
    }
	
	public boolean isLoadingWorld() {
		return loadWorld;
	}
	
	private void setIsLoadingWorld(boolean loadWorld) {
		this.loadWorld = loadWorld;
	}

}
