package oops;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Checked_exception
{

	public static void main(String[] args) throws FileNotFoundException, InterruptedException
	{
		FileInputStream f = new FileInputStream("E://Book.xlsx");     //cursor on error - add throws- filenotfound exception
		System.out.println("started");          //cursor on error - add throws- interrupted exception
		Thread.sleep(5000);
		System.out.println("stopped");

	}

}
