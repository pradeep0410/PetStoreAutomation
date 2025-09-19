package api.test;

import org.testng.annotations.Test;

public class Pets {
	
	@Test(description = "Verify my pets", priority = 1)
	public void myPets() {
		System.out.println("My Pets here");
	}

}
