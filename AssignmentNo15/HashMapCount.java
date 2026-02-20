import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

public class HashMapCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the sentence :");
		String sentence = sc.nextLine();
		String data[] = sentence.split(" ");
		
		HashMap< String ,Integer> map = new HashMap<>();
		
		for (String st : data) 
		{
			
			if(map.containsKey(st)) {
				
				map.put(st, map.get(st)+1);
				
			}
			else
			{
				map.put(st, 1);
			}
		}
		System.out.println("Word Occurrences: ");
		for (String set : map.keySet()) {
			System.out.println(set +"  "+map.get(set));
		}
		
		
	}
}
