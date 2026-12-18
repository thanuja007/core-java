package svpcet;
	class Janthuvu{
		void sound() {
			System.out.println("Animal makes sound");
		}
	}
	class Turtle extends Janthuvu{
		@Override
		void sound() {
			System.out.println("Turtle sounds");
		}
	}
	class Fox extends Janthuvu{
		@Override
		void sound() {
			System.out.println("Fox sounds");
		}
	}
public class Runtime {
	public static void main(String[] args) {
		Janthuvu a;
		a=new Turtle();
		a.sound();
		a=new Fox();
		a.sound();
	}
}