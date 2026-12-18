package svpcet;
interface anim{
	void sound();
	void eat();
}
class giraffe implements anim{
	public void sound() {
		System.out.println("grirafee barks");
	}
	public void eat() {
		System.out.println("giraffe eat leaves");
	}
}
public class Demo8 {
public static void main(String[] args) {
	giraffe d=new giraffe();
	d.eat();
}
}

