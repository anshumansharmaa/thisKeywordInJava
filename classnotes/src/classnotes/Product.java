package classnotes;

public class Product {
	int p_id;
	String p_name;
	double p_price;

	Product() {
		System.out.println("Hello Product!");
	}

	Product(int p_id, String p_name, double p_price) {
		this(p_id, p_name);
		this.p_price = p_price;
	}

	Product(int p_id, String p_name) {
		this(p_id);
		this.p_name = p_name;
	}

	Product(int p_id) {
		this.p_id = p_id;
	}

	public static void main(String[] args) {
		Product p1 = new Product();
		Product p2 = new Product(101, "Laptop", 75000);
		Product p3 = new Product(102, "Mobile");
		Product p4 = new Product(103);
	}
}