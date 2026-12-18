package Basicos;



import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;

public class Colecciones {
	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<>();

		al.add("UNO");
		al.add("DIOS");
		al.add("TRES");
		al.add("TRES");
		
		System.out.println(al);

		al.addFirst("CERO");

		al.remove(4);

		al.set(2, "DOS");

		System.out.println(al);

		System.out.println(al.size());

		for (String dato : al) {
			System.out.println(dato);
		}

		HashSet<String> hs = new HashSet<>();

		hs.add("UNO");
		hs.add("DIOS");
		hs.add("TRES");
		hs.add("TRES");

		System.out.println(hs);
		
//		hs.addFirst("CERO");

		hs.remove("DIOS");

//		hs.set(2, "DOS");

		System.out.println(hs);

		System.out.println(hs.size());

		for (String dato : hs) {
			System.out.println(dato);
		}
		
		HashMap<String, Integer> map = new HashMap<>();
		
		map.put("UNO", 1);
		map.put("DOS", 2);
		
		System.out.println(map.get("DOS"));
		
		for(Entry<String, Integer> par : map.entrySet()) {
			System.out.println(par.getKey() + ": " + par.getValue());
		}
		
		
	}
}
