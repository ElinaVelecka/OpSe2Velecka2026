package main;

import gui.guiFahrraederUndZubehoer.FahrraederUndZubehoerControl;
import guiFahrradgeschaeft.FahrradgeschaeftControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new FahrradgeschaeftControl(primaryStage);
		
		Stage fensterFahrraederUndZubehoer = new Stage();
		new FahrraederUndZubehoerControl(fensterFahrraederUndZubehoer);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
	
	// giant revolt, 456, Gravelbike,Herren, L,XL
}
