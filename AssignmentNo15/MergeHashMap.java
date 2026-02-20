import java.util.HashMap;
import java.util.Scanner;

public class MergeHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		HashMap<Integer, String> map1 = new HashMap<>();
		System.out.println("enter the Element :");

		int n= sc.nextInt();
        
        for (int i = 0; i < n; i++) {
        	 System.out.println("Enter key:");
        int key = sc.nextInt();
        System.out.println("Enter value:");

        String value = sc.next();

        map1.put(key, value);
        }
        System.out.println("First HashMap : "+map1);
		
		HashMap<Integer, String> map2 = new HashMap<>();
		System.out.println("enter the Element :");

		int n1= sc.nextInt();
       
        for (int i = 0; i < n1; i++) {
        	 System.out.println("Enter key:");
        int key = sc.nextInt();
        System.out.println("Enter value:");

        String value = sc.next();

        map2.put(key, value);
        }
        System.out.println("Second HashMap : "+map2);
        map1.putAll(map2);
        
        System.out.println("Merge HashMap : "+map1);
        
	}

}
