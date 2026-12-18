package svpe;
import java.util.*;
public class Methods {
public static void main(String[] args) {
	ArrayList<String> s=new ArrayList<>();//here <String> is the wrapper class
	s.add("Vaishnavi");
	s.add("priya");
	s.add("Sai");
	s.add("Moulisha");
	System.out.println("students"+s);
	System.out.println(s.get(0));
	s.set(1, "kiran");
	System.out.println("students"+s);
	s.remove("Priya");
	System.out.println("students"+s);
	System.out.println("students"+s.size());
	System.out.println("is sai present "+s.contains("sai"));
}
}
