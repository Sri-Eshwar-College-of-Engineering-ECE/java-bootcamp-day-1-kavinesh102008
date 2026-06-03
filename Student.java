
public class Student {
	String name="Raj";
	int rollNo=101;
	
	void display() {
		String college="ABC Engineering Collge";
		System.out.println("Name: "+name);
		System.out.println("Roll No: "+rollNo);
		System.out.println("College: "+college);
	}

	public static void main(String[] args) {
		Student s=new Student();
		s.display();
		

	}

}
