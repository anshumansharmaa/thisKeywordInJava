package classnotes;

public class Employee {
	int e_id;
	String e_name;
	double e_salary;

	Employee() {
		System.out.println("Hello Employee!");
	}

	Employee(int e_id, String e_name, double e_salary) {
		this(e_id, e_name);
		this.e_salary = e_salary;
	}

	Employee(int e_id, String e_name) {
		this(e_id);
		this.e_name = e_name;
	}

	Employee(int e_id) {
		this.e_id = e_id;
	}

	public static void main(String[] args) {
		Employee e1 = new Employee();
		Employee e2 = new Employee(101, "Ravi", 50000);
		Employee e3 = new Employee(102, "Sita");
		Employee e4 = new Employee(103);
	}
}