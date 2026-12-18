package svpcet;

public class method {
	Class A{
		void run() {
			System.out.println("running");
		}
	}
	Class B extends A{
		void stop() {
			System.out.println("stopped");
		}
	}
	Class C extends A,B{
	}
	public class Demo1{
		public static void main(String[]args) {
			B b=new B();
			b.run();
			b.stop();
			
		}
	}

	


