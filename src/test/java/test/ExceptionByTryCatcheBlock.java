package test;

import java.io.File;


import org.testng.annotations.Test;

public class ExceptionByTryCatcheBlock {

	@Test
	public void exceptionByTryCatcheBlock() {
		
		try{
		int a=0/9;}
		catch(ArithmeticException e) {
			e.printStackTrace();
		}
		
		System.out.println("EXECPTIO_HANDLED");
	}
}
