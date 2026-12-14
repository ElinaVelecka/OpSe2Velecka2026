package business;

import java.util.ArrayList;

public class Fahrrad {
	
    private String name;
    private String rahmennummer;
    private String fahrradtyp;
    private char damenHerrenKinder;
    private ArrayList<String> groessen;
    
    public Fahrrad(String name, String rahmennummer, String fahrradtyp,	char damenHerrenKinder, String [] groessen){
    	if(groessen == null) {
			throw new IllegalArgumentException("Groesse fehlt");
		}
    	this.name = name;
      	this.rahmennummer = rahmennummer;
       	this.fahrradtyp = fahrradtyp;
       	this.damenHerrenKinder = damenHerrenKinder;
       	setGroessenAusStringArray(groessen);
       	
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRahmennummer() {
		return rahmennummer;
	}

	public void setRahmennummer(String rahmennummer) {
		this.rahmennummer = rahmennummer;
	}

	public String getFahrradtyp() {
		return fahrradtyp;
	}

	public void setFahrradtyp(String fahrradtyp) {
		this.fahrradtyp = fahrradtyp;
	}

	public char getDamenHerrenKinder() {
		return damenHerrenKinder;
	}

	public void setDamenHerrenKinder(char damenHerrenKinder) {
		this.damenHerrenKinder = damenHerrenKinder;
	}

	public ArrayList<String> getGroessen() {
		return groessen;
	}

	public void setGroessen(ArrayList<String> groessen) {
		this.groessen = groessen;
	}
	
	private void setGroessenAusStringArray(String [] groessen) {
		
		this.groessen = new ArrayList<String>();
		
		for(int i = 0; i<groessen.length;i++) {
			this.groessen.add(groessen[i]);
		}
	}
	
 	public String getGroessenAlsString(char trenner) {
		String ergebnis = "";
		int i = 0;
		for(i = 0; i < this.getGroessen().size() - 1; i++) {
			ergebnis = ergebnis + this.getGroessen().get(i) + trenner; 
		}
		return ergebnis	+ this.getGroessen().get(i);
	}
	
	public String gibFahrradZurueck(char trenner){
  		return this.getName() + trenner 
  			+ this.getRahmennummer() + trenner
  			+ this.getFahrradtyp() + trenner
  		    + this.getDamenHerrenKinder() + trenner + "\n"
  		    + this.getGroessenAlsString(trenner) + "\n";
  	}
}

