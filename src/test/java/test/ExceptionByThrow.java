package test;

import java.io.File;


import org.testng.annotations.Test;

public class ExceptionByThrow {

	@Test
	public void exceptionByTryCatcheBlock() {
		
		try{
		throw new ArithmeticException();}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("EXECPTIO_HANDLED");
	}
}
