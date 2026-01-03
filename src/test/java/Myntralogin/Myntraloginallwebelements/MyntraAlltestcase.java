package Myntralogin.Myntraloginallwebelements;

import org.testng.annotations.Test;

import Utility.BaseClass;

public class MyntraAlltestcase extends BaseClass

{
	
	@Test
	
	public void TC_01Hoverover1() throws InterruptedException
	{
		MyntraHomescreen S2 =new MyntraHomescreen(driver);
		S2.menhoverover();
	}
	@Test
	

	public void Tc_02AsociateDropdown() throws InterruptedException
	{
		MyntraHomescreen S2 = new MyntraHomescreen(driver);
		S2.AossciateDropdown();
		S2.ListofAssociate();
	}
	@Test
	

	public void Testcase03_Doublecilck() throws InterruptedException
	{
		MyntraHomescreen S2 =new MyntraHomescreen(driver);
		S2.shoesselectclick();
		S2.Menradiobutton();	
	}

	

}
