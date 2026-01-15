package JavaPackage;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Coll_PriorityQueue 
{
	public static void main(String[] args)
	{
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>(Comparator.reverseOrder());
		pq.add(100);
		pq.add(12);
		pq.add(1);
		pq.offer(10);
		pq.add(220);
		pq.offer(200);
		pq.add(1020);
		pq.add(120);
		pq.add(20);
		pq.add(40);
		pq.add(4);
		
		System.out.println(pq);
		
	}

}