package bcg.DCO;

import org.testng.annotations.Test;

public class Iforelse {
	@Test
	public void controlState() {
		 
		int age = 20;
		if (age>=18) {
			System.out.println("Eligible to Vote");
		}
		else {
			System.out.println("Not Elibile to Vote");
		}
	}
	@Test
	public void SwitchCase() {
	
	int day = 1;
	switch(day) {
	    case 1: System.out.println("Monday"); break;
	    case 2: System.out.println("Tuesday"); break;
	    default: System.out.println("Invalid day");
	}
	
	for (int i = 1; i <= 5; i++) {
	    System.out.println("Iteration: " + i);
	}
	
	int i = 1;
	while (i <= 3) {
	    System.out.println("Value: " + i);
	    i++;
	}
	int j = 5;
	do {
	    System.out.println("Value: " + j);
	    j--;
	} while (j > 0);


	}

}
