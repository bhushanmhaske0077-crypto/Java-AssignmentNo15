
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
public class SortHashMapValue 
{

	public static void main(String[] args) 
	{
		  HashMap< Integer, String> map = new HashMap<>();
		  map.put(1006, "Bhushan");
			map.put(1003, "Rahul");
			map.put(1002, "Pawan");
			map.put(1000, "Shivam");
			map.put(1001, "Tushar");
			map.put(1007, "Shubham");

	        List<Map.Entry<Integer , String>> list = new ArrayList<>(map.entrySet());

	        list.sort(Map.Entry.comparingByValue());

	        for(Map.Entry< Integer ,String> entry : list)
	        {
	            System.out.println(entry.getKey() + " = " + entry.getValue());
	        }
	}
}
