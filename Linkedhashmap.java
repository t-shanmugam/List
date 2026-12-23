package Project1;
import java.util.*;
public class Linkedhashmap {
	public static void main(String[] args) {
		LinkedHashMap <Integer,String> s=new LinkedHashMap<>();
		s.put(1, "sagar");
		s.put(2, "giri");
		s.put(3, "gani");
		System.out.println(s.get(1));
		System.out.println(s.containsKey(2));
		System.out.println(s.containsValue("giri"));
		System.out.println(s.size());
		s.remove(1);
		System.out.println(s);
		s.replace(2,"siva");
		System.out.println(s);
	}

}
