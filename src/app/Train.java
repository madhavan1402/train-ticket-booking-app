package app;

public class Train {
	int trainNo;
	String source;
	String destination;
	int total_seats;
	int available_seats;
	int fare;
	
	Train(int n, String src, String dest, int tot, int fare){
		this.trainNo = n;
		this.source = src;
		this.destination = dest;
		this.total_seats = tot;
		this.available_seats = tot;
		this.fare = fare;
	}
}
