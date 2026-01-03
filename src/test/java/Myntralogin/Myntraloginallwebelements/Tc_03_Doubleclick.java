package Myntralogin.Myntraloginallwebelements;

import org.testng.annotations.Test;

import Utility.BaseClass;

public class Tc_03_Doubleclick extends BaseClass {
	
	@Test
	
	public void Testcase03_Doublecilck() throws InterruptedException
	{
		MyntraHomescreen S2 =new MyntraHomescreen(driver);
		S2.shoesselectclick();
		S2.Menradiobutton();	
	}

}
