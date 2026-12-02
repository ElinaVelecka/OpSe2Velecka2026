package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import fabric.Creator;
import fabric.CsvCreator;
import fabric.Product;
import fabric.TxtCreator;

public class FahrradgeschaeftModel {
	
	private Fahrrad fahrrad;

	public FahrradgeschaeftModel() {
		return;
	}

	public Fahrrad getFahrrad() {
		return fahrrad;
	}

	public void setFahrrad(Fahrrad fahrrad) {
		this.fahrrad = fahrrad;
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
	      			this.fahrrad = new Fahrrad(zeile[0], 
	      				zeile[1], 
	      				zeile[2], 
	      				zeile[3].charAt(0), 
	      				zeile[4].split("_"));
	      				reader.schliesseDatei();
	      	  			
		}
			
		public void schreibeFahrraederInCsvDatei() throws IOException {
			
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
				aus.write(fahrrad.gibFahrradZurueck(';'));
				aus.close();
		}

		
	

}
