package Myntralogin.Myntraloginallwebelements;

import org.testng.annotations.Test;

import Utility.BaseClass;

public class TC_01Hoverover extends BaseClass 

{
	@Test
	public void TC_01Hoverover1() throws InterruptedException
	{
		MyntraHomescreen S2 =new MyntraHomescreen(driver);
		S2.menhoverover();
	}

}
