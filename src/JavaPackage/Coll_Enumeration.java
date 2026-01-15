package JavaPackage;

//import java.util.Enumeration;
//import java.util.Vector;

//public class Coll_Enumeration {
//
//	public static void main(String[] args) {
//		Vector<Integer> v = new Vector<Integer>();
//
//		v.add(100);
//		v.add(200);
//		v.add(300);
//		v.add(400);
//		v.add(100);
//		v.add(500);
//		v.add(600);
//
//		Enumeration<Integer> en = v.elements();
//		while (en.hasMoreElements()) {
//			Integer i = en.nextElement();
//			if (i == 200) {
//				System.out.println("Found");
//			}
//			System.out.println(i);
//		}
//	}
//
//}




import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class Coll_Enumeration {

	public static void main(String[] args) {
		ArrayList<Integer> v = new ArrayList<Integer>();

		v.add(100);
		v.add(200);
		v.add(301);
		v.add(401);
		v.add(100);
		v.add(500);
		v.add(600);
//		System.out.println(v);
		
		Iterator<Integer> en = v.iterator();
		while (en.hasNext()) {
			Integer i = en.next();
			if (i % 2 == 0)              // only print even values in arraylist
				System.out.println(i);
			else
				en.remove();
		}
		
		System.out.println(v);
	}

}