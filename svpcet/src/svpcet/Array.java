package svpcet;
import java.util.*;
public class Array {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Siri");
		s.add("Nandu");
		s.add("Manoj");
		s.add("Mothish");
		System.out.println("Students"+s);
		System.out.println(s.get(0));
		s.set(1, "Thanu");
		System.out.println("Students"+s);
		s.remove("Mothish");
		System.out.println("Student"+s);
		System.out.println("size: "+s.size());
		System.out.println("Is Siri present:"+s.contains("Siri"));
	}
}