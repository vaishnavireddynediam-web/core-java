package svpe;

import java.util.*;

public class Hashmap {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"Vaishu");
		s.put(102,"mooli");
		s.put(103,"sai");
		s.put(104,"Bindu");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Vaishu"));
		System.out.println(s.size());
		s.remove(103);
		System.out.println(s);
		System.out.println(s.isEmpty());
		s.clear();
		System.out.println(s);	
	}
}
