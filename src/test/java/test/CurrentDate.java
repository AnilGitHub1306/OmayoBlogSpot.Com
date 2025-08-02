package test;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.annotations.Test;

public class CurrentDate {

	@Test
	public void currentdate()
	{
		Date d= new Date();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd & hh:mm:ss");
		String date = sdf.format(d);
		
		System.out.println(date);
	}
}
