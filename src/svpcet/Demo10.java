package svpcet;
abstract class Anim{
	abstract void sound();
		void eat() {
			System.out.println("animal is eating");
		}
	}
	class Lion extends Anim{
		@Override
		void sound() {
			System.out.println("lion barks");
		}
	}
	class Leapord extends Anim{
		@Override
		void sound() {
			System.out.println("leapord meows");
		}
}
public class Demo10 {
	public static void main(String[] args) {
		Lion a=new Lion();
		a.sound();
		Leapord c=new Leapord();
		c.sound();
	}



}
