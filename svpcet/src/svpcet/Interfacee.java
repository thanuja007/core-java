package svpcet;
interface Ani{
	void sound();
	void eat();
}
class Lamb implements Ani{
	public void sound() {
		System.out.println("Lamb sounds");
	}
	public void eat() {
		System.out.println("Lamb is eating Leaves");
	}
}

public class Interfacee {
	public static void main(String[] args) {
		Lamb d=new Lamb();
		d.sound();
		d.eat();
	}

}
