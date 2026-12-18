package svpcet;
import java.util.*;
public class Mapinterface {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"Thanu");
		s.put(102,"Uday");
		s.put(103,"Mahi");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Mahi"));
		System.out.println(s.size());
		s.remove("Thanu");
		System.out.println(s);
		
	}

}
