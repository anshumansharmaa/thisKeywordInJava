package classnotes;

public class Customerr {
	int c_id;
	String c_name;
	String c_city;

	Customerr() {
		System.out.println("Hello Customer!");
	}

	Customerr(int c_id, String c_name, String c_city) {
		this(c_id, c_name);
		this.c_city = c_city;
	}

	Customerr(int c_id, String c_name) {
		this(c_id);
		this.c_name = c_name;
	}

	Customerr(int c_id) {
		this.c_id = c_id;
	}

	public static void main(String[] args) {
		Customerr c1 = new Customerr();
		Customerr c2 = new Customerr(1, "Raj", "Delhi");
		Customerr c3 = new Customerr(2, "Neha");
		Customerr c4 = new Customerr(3);
	}
}