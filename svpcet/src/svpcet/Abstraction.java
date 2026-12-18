package svpcet;
abstract class Anim{
	abstract void sound();
	void eat() {
		System.out.println("Animal is eating");
	}
	
}
class Tiger extends Anim{
	@Override
	void sound() {
		System.out.println("Tiger shouts");
	}
}
class Tigwife extends Anim{
	@Override
	void sound() {
		System.out.println("Tigwife shouts louder");
	}
}
public class Abstraction {
	public static void main(String[] args) {
		Tiger a=new Tiger();
		a.eat();
		a.sound();
		Tigwife c=new Tigwife();
		c.sound();
	}

}
