package JavaPackage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Exception5 {
	public static void main(String[] args) {
		
		try(FileInputStream fin = new FileInputStream("abc.txt");Scanner sc = new Scanner(System.in)) {
			

		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} 
		

		System.out.println("Hello..........1");
		System.out.println("Hello..........1");

		System.out.println("Program successfully terminated");
	}
}