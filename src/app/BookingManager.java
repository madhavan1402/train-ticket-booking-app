package app;

import java.util.*;

public class BookingManager {
	Scanner sc = new Scanner(System.in);
	
	ArrayList<User> users = new ArrayList<>();
	ArrayList<Train> trains = new ArrayList<>();
	HashMap<Integer, Ticket> tickets = new HashMap<>();
	
	User curr_user = null;
	int nextPNR = 1000;
	
	BookingManager(){
		seedTrains();
	}
	
	void seedTrains() {
		trains.add(new Train(101, "CBE", "BLR", 50, 200));
		trains.add(new Train(102, "CHN", "BLR", 50, 200));
		trains.add(new Train(103, "CBE", "CHN", 50, 200));
	}
	
	void showWelcomeMenu() {
		
		while(true) {
			System.out.println("--- Welcome to Train Booking App ---");
			System.out.println("1) Register");
			System.out.println("2) Login");
			System.out.println("3) Exit");
			System.out.print("Choose Options: ");
			int ch = sc.nextInt();
			
			if(ch == 1) {
				register();
			}else if(ch == 2) {
				login();
			}else if(ch == 3){
				System.out.println("Thank You! Good Bye");
			}else {
				System.out.println("Invalid option");
			}
			
		}
	}
	
	void register() {
		System.out.print("Enter a username: ");
		String uname = sc.next();
		
		for(User u : users) {
			if(u.user_name.equals(uname)) {
				System.out.println("Username already exists");
				return;
			}
		}
		
		System.out.print("Enter a password: ");
		String pass = sc.next();
		
		users.add(new User(uname, pass));
	}
	
	void login() {
		System.out.print("Enter a username: ");
		String uname = sc.next();
		
		System.out.print("Enter a password: ");
		String pass = sc.next();
		
		for(User u : users) {
			if(u.user_name.equals(uname) && u.password.equals(pass)) {
				curr_user = u;
				System.out.println("Login Successfully! Welcome "+uname);
				showUserMenu();
				return;
			}
		}
		System.out.println("Invalid username or password!");
	}
	
	void showUserMenu() {
		
		while(curr_user != null) {
			System.out.println("1) List the Trains: ");
			System.out.println("2) Search Trains: ");
			System.out.println("3) Book Tickets: ");
			System.out.println("4) Cancel Tickets: ");
			System.out.println("5) Show my History: ");
			System.out.println("6) Logout");
			
			System.out.print("Choose: ");
			
			int ch = sc.nextInt();
			
			if(ch == 1) {
				listTrains();
			}else if(ch == 2) {
				searchTrains();
			}else if(ch == 3) {
				bookTickets();
			}else if(ch == 4) {
				cancelTickets();
			}else if(ch == 5) {
				showHistory();
			}else if(ch == 6) {
				curr_user = null;
				System.out.println("Logout Successfully!");
			}else {
				System.out.println("Invalid choice!");
			}
		}
	}
	
	void listTrains() {
		System.out.println("\nTrain No | Route | Seats | Fare");
		
		for(Train t : trains) {
			System.out.println(
					t.trainNo+" | "+
					t.source+" -> "+t.destination+" | "+
					t.available_seats+"/"+t.total_seats+" | "+
					t.fare
			);
		}
	}
	
	void searchTrains() {
		System.out.println("Enter Source: ");
		String src = sc.next();
		
		System.out.println("Enter Destination: ");
		String dest = sc.next();
		
		boolean found = false;
		for(Train t : trains) {
			if(t.source.equalsIgnoreCase(src) && t.destination.equalsIgnoreCase(dest)) {
				System.out.println(
						t.trainNo+" | "+
						t.source+" -> "+t.destination+" + "+
						t.available_seats+"/"+t.total_seats+" | "+
						t.fare
				);
				found = true;
			}
		}
		if(!found) {
			System.out.println("No trains found for "+src+" -> "+dest);
		}
	}
	
	//Helper to find the Train
	Train findTrain(int trainNo) {
		for(Train t : trains) {
			if(t.trainNo == trainNo) {
				return t;
			}
		}
		return null;
	}
	
	void bookTickets() {
		//Choose Train
		if(curr_user == null) {
			System.out.println("Please login first!");
			return;
		}
		
		System.out.println("Enter a Train nummber to book: ");
		int trainNo = sc.nextInt();
		
		Train t = findTrain(trainNo);
		
		if(t == null) {
			System.out.println("Invalid train number");
			return;
		}
		
		//Add seat and availability check
		System.out.println("How many seats you want? ");
		int seats = sc.nextInt();
		
		if(seats <= 0) {
			System.out.println("Invalid number of seats");
			return;
		}
		
		if(seats > t.available_seats) {
			System.out.println("Not enough seats available! Only "+t.available_seats+" are left");
			return;
		}
		
		//update seats
		t.available_seats -= seats;
		
		//generate pnr
		int pnr = nextPNR;
		nextPNR++;
		
		int total_price = seats * t.fare;
		
		//create ticket
		Ticket ticket = new Ticket(pnr, curr_user.user_name, t.trainNo, seats, total_price);
		
		//store ticket
		tickets.put(pnr, ticket);
		
		//user history
		curr_user.history.add(ticket);
		
		System.out.println("\nTickets Booked Successfully!");
		System.out.println("PNR: "+pnr);
		System.out.println("Train no: "+ t.trainNo+" ("+t.source+" -> "+t.destination+")");
		System.out.println("Seats: "+seats);
		System.out.println("Price: "+total_price);
	}
	
	void showHistory() {
		if(curr_user == null) {
			System.out.println("Please login first!");
			return;
		}
		
		if(curr_user.history.isEmpty()) {
			System.out.println("No Tickets Booked yet.");
			return;
		}
		
		System.out.println("/nYour Booking History:");
		for(Ticket t : curr_user.history) {
			System.out.println("PNR: "+t.pnr+" | Train no: "+t.trainNo+" | Seats: "+t.seats+" | Price: "+t.total_price);
		}
	}
	
	void cancelTickets() {
		if(curr_user == null) {
			System.out.println("Please login first!");
			return;
		}
		
		System.out.println("Enter your PNR no: ");
		int pnr = sc.nextInt();
		
		Ticket tk = tickets.get(pnr);
		
		if(tk == null || !tk.user_name.equals(curr_user.user_name)) {
			System.out.println("No such tickets found for you!");
			return;
		}
		
		Train t = findTrain(tk.trainNo);
		if(t != null) {
			t.available_seats += tk.seats;
		}
		
		tickets.remove(pnr);
		
		curr_user.history.removeIf(x -> x.pnr == pnr);
		
		System.out.println("Ticket with PNR "+pnr+" cancelled successfully!");
	}
}
