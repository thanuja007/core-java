package svpcet;

class A1 {
	void run() {
		System.out.println("running");
	}
}
class B1 extends A1 {
	void stop() {
		System.out.println("stopped");
	}
}
class C1 extends B1 {
	void dance() {
		System.out.println("dancing");
	}
}

public class Multilevel {
	public static void main(String[] args) {
		 C1 c=new C1();
		c.run();
		c.stop();
		c.dance();
	}

}
