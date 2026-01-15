package JavaPackage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Exception4 
{
		public static void main(String[] args) 
		{
			FileInputStream fin = null;
			try {
				fin = new FileInputStream("abc.txt");

			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} finally {
				if (fin != null) {
					try {
						fin.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
				System.out.println("Finnallyyy............");
			}

			System.out.println("Hello..........1");
			System.out.println("Hello..........1");

			System.out.println("Program successfully terminated");
		}

}
