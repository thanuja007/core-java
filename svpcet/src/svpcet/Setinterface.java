package svpcet;
import java.util.*;
public class Setinterface {
	public static void main(String[] args) {
		Set<String> name=new HashSet<>();
		name.add("dog");
		name.add("cat");
		name.add("pig");
		System.out.println(name);
		System.out.println(name.contains("dog"));
		name.remove("dog");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
		
				
	}
}
