package svpcet;

interface Animals{
	void sound();
	void eat();
}
class manas implements Animals{
	public void sound() {
		System.out.println("manas barks");
	}
	public void eat() {
		System.out.println("manas eat leaves");
	}
}
public class Demo11{
public static void main(String[] args) {
	manas d=new manas();
	d.eat();
}
}
