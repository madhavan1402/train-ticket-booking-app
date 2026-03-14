package app;

public class Ticket {
	int pnr;
	String user_name;
	int trainNo;
	int seats;
	int total_price;
	
	Ticket(int pnr, String user, int trainNo, int seats, int total_price){
		this.pnr = pnr;
		this.user_name = user;
		this.trainNo = trainNo;
		this.seats = seats;
		this.total_price = total_price;
	}
	
}
