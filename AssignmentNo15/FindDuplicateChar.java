import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FindDuplicateChar {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        	HashMap<Character,Integer> map = new HashMap<>();
		System.out.println("Enter the paragraph :");
		String st =sc.next();
		
		char arr[] = st.toCharArray();
		for (int i = 0; i < arr.length; i++) {
			char ch=arr[i];
		   if(map.containsKey(ch))
			 map.put(ch, map.get(ch) + 1);
		
			else
				map.put(ch, 1);
		   
		}
		 System.out.println("Duplicate characters:");

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " - " + entry.getValue());
            }
	

		
		

	}

	}
}

