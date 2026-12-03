package gui.guiFahrraederUndZubehoer;

import business.FahrradgeschaeftModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonVelecka;

public class FahrraederUndZubehoerControl implements ObserverVonVelecka {	
	
	private FahrraederUndZubehoerView fahrraederUndZubehoerView;
	private FahrradgeschaeftModel fahrradgeschaeftModell;
	
	public FahrraederUndZubehoerControl(Stage primaryStage){
 		this.fahrradgeschaeftModell = FahrradgeschaeftModel.getInstance(); 		
 		this.fahrraederUndZubehoerView = new FahrraederUndZubehoerView(this, primaryStage,fahrradgeschaeftModell);
 		this.fahrradgeschaeftModell.addObserverVonVelecka(this);
 		
	}

	@Override
	public void update() {
		this.fahrraederUndZubehoerView.zeigeFahrraederAn();
		
		
	}

}
