package fabric;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CsvReader  extends Product{
	
	private BufferedReader ein;
	
	
	public CsvReader() throws IOException{
		ein = new BufferedReader(new FileReader("Fahrrad.csv"));
		
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		// TODO Auto-generated method stub
		return ein.readLine().split(";");
	}

	@Override
	public void schliesseDatei() throws IOException {
		
		if(ein != null) {
			ein.close();
		}
		
	}

}
