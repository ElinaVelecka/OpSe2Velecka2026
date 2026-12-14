package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FahrradTest {

	@Test
	 void testKonstruktorFahrrad() {
		Fahrrad fahrrad= new Fahrrad("Giant Revolt", "456", "Gravelbike", 'h' ,new  String [] {"L","XL"});
		
		
		assertTrue(()-> fahrrad.getName().equals("Giant Revolt"));
		
		
		
	}
	
	@Test
	 void testKonstruktorGrossen() {
		
		assertThrows(IllegalArgumentException.class, ()-> new Fahrrad("Giant Revolt", "456", "Gravelbike", 'h', null));
		
	}

}

//giant revolt, 456, Gravelbike,Herren, L,XL
