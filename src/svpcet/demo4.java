package svpcet;

	class Parent {
	    int number = 200;

	    void display() {
	        System.out.println("Parent");
	    }
	}

	class Child extends Parent {
	    int number = 300;

	    void show() {
	        System.out.println(super.number);
	    }
	}

	public class demo4 {
	    public static void main(String[] args) {
	        Child C = new Child();
	        C.show();
	    }
	}
