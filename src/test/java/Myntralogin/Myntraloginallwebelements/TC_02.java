package Myntralogin.Myntraloginallwebelements;

import org.testng.annotations.Test;

import Utility.BaseClass;

public class TC_02 extends BaseClass
{
	
	@Test
	
	public void Tc_02AsociateDropdown() throws InterruptedException
	{
		MyntraHomescreen S2 = new MyntraHomescreen(driver);
		S2.AossciateDropdown();
		S2.ListofAssociate();
	}

}
