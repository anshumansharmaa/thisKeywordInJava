package classnotes;

public class Student {
	int s_id;
	String s_name;
	double s_marks;

	Student() {
		System.out.println("Hello Student!");
	}

	Student(int s_id, String s_name, double s_marks) {
		this(s_id, s_name);
		this.s_marks = s_marks;
	}

	Student(int s_id, String s_name) {
		this(s_id);
		this.s_name = s_name;
	}

	Student(int s_id) {
		this.s_id = s_id;
	}

	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student(1, "Rahul", 85.5);
		Student s3 = new Student(2, "Amit");
		Student s4 = new Student(3);
	}
}
