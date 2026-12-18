package svpcet;

public class Employee {
	String name;
	String college;
	int age=21;
	
	Employee(String college){
		this.college=college;
	}
	void display() {
		System.out.println(name);
		System.out.println(college);
		System.out.println(age);
	}
	public static void main(String[] args) {
		Employee e=new Employee("Svpcet");
		e.display();
		Employee e1=new Employee("Svpp");
		e1.display();
		Employee e2=new Employee("Saps");
		e2.display();
	}

}
