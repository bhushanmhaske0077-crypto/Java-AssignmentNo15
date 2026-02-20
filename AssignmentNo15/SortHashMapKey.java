import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class SortHashMapKey {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashMap< Integer, String> map = new HashMap<>();
//		
		map.put(1006, "Bhushan");
		map.put(1003, "Rahul");
		map.put(1002, "Pawan");
		map.put(1000, "Shivam");
		map.put(1001, "Tushar");
		map.put(1007, "Shubham");
		
		TreeMap<Integer, String> sort = new TreeMap<>(map);
		
		System.out.println("Sorted Key :"+map);
		
	
//		
		
	}
}

