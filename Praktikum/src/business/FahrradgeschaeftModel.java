package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import fabric.Creator;
import fabric.CsvCreator;
import fabric.Product;
import fabric.TxtCreator;
import ownUtil.ObservableVonVelecka;
import ownUtil.ObserverVonVelecka;

public class FahrradgeschaeftModel implements ObservableVonVelecka {
	
	private ArrayList<Fahrrad> fahrrad = new ArrayList<Fahrrad>();
	
	private static FahrradgeschaeftModel theInstance;
	
	private Vector<ObserverVonVelecka>observers = new Vector <ObserverVonVelecka>();


	private FahrradgeschaeftModel() {
		
	}
	
	public static FahrradgeschaeftModel getInstance() {
		
		if(theInstance == null) {
			theInstance = new FahrradgeschaeftModel();
		}
		return theInstance;
		
	}
	
	

	public ArrayList<Fahrrad> getFahrrad() {
		return fahrrad;
	}

	public void addFahrrad(Fahrrad fahrrad) {
		this.fahrrad.add(fahrrad);
		notifyObserversVonVelecka();
	} 
	
	
	 public void leseAusDatei(String typ) throws IOException{
		 
		 Creator creator;
		 if(typ.equals("csv")) {
			 creator = new CsvCreator();
			 
		 }else if(typ.equals("txt")) {
			 creator = new TxtCreator();
		 }else {
			 throw new IllegalArgumentException("ungültig");
		 }
	    	
	      		
	      		Product reader = creator.factoryMethod();
	      			String[] zeile = reader.leseAusDatei();
	      			this.fahrrad.add(new Fahrrad(zeile[0], 
	      				zeile[1], 
	      				zeile[2], 
	      				zeile[3].charAt(0), 
	      				zeile[4].split("_")));
	      				reader.schliesseDatei();
	      				notifyObserversVonVelecka();
	      	  			
		}
			
		public void schreibeFahrraederInCsvDatei() throws IOException {
			
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
				for(Fahrrad fahrrad : fahrrad) {
				aus.write(fahrrad.gibFahrradZurueck(';'));
				}
				aus.close();
		}

		@Override
		public void addObserverVonVelecka(ObserverVonVelecka obs) {
			this.observers.addElement(obs);
			
			
		}

		@Override
		public void removeObserverVonVelecka(ObserverVonVelecka obs) {
			this.observers.removeElement(obs);
			
		}

		@Override
		public void notifyObserversVonVelecka() {
			
			for( ObserverVonVelecka obs : this.observers) {
				obs.update();
			}
			
		}

		
	

}
