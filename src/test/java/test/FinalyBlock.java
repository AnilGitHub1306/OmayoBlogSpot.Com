package test;

import org.testng.annotations.Test;

public class FinalyBlock {

	@Test
	public void exceptionByTryCatcheBlock(){
		
		
		try{int a=0/9;}
		catch(ArithmeticException e)
			{e.printStackTrace();}
		finally{System.out.println("Finally block executed");}
		System.out.println("EXECPTIO_HANDLED");
		
		
	}
}
