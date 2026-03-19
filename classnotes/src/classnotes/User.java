package classnotes;

public class User {
	int u_id;
	String u_name;
	String u_email;

	User() {
		System.out.println("Hello User!");
	}

	User(int u_id, String u_name, String u_email) {
		this(u_id, u_name);
		this.u_email = u_email;
	}

	User(int u_id, String u_name) {
		this(u_id);
		this.u_name = u_name;
	}

	User(int u_id) {
		this.u_id = u_id;
	}

	public static void main(String[] args) {
		User u1 = new User();
		User u2 = new User(1, "Ankit", "ankit@gmail.com");
		User u3 = new User(2, "Priya");
		User u4 = new User(3);
	}
}