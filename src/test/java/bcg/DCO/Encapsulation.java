package bcg.DCO;

import org.testng.annotations.Test;

public class Encapsulation {
	
	private String name;
	
	@Test
	 public void setName(String newName) {
	        name = newName;
	    }
	
       @Test
	    public String getName() {
	        return name;
	    }

}
