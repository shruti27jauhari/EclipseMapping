package Map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class MapSet {
		
	public static void main(String[] args) {
	HashMap<String, List<String>> movies_2025 = new HashMap<>();
	List<String> cast1 = Arrays.asList("Ranvir Singh", "Akshay Khanna", "Sanjay Datta" ,"Sara Arjun");
	movies_2025.put("Dhurandhar", cast1);
	List<String> cast2 = Arrays.asList("Ranvir Singh", "Ajay Devgan", "Arjun Kapoor", "Deepika Padukon");
	movies_2025.put("Singham Again", cast2);
	
	
    int count = 0;

    for (List<String> cast : movies_2025.values()) {
        if (cast.contains("Ranvir Singh")) {
            count++;
        }
    }
    System.out.println("Ranvir Singh did " + count + "Movies in 2025");

	}
	
}
