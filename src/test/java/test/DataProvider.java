package test;

import org.testng.annotations.Test;

public class DataProvider {
	
	@org.testng.annotations.DataProvider(name="dataSupplier")
	public Object[][] dataSupplyMethod()
	{
		Object [][] data = {{"admin1", "pass1", "Test1"}};
		return data;
	}

	@Test(dataProvider="dataSupplier")
	public void dataproviderlogIn(String userName, String password, String test) {
		
		System.out.println("userName: "+userName);
		System.out.println("password: "+password);
		System.out.println("test: "+test);
	}
}
