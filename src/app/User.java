package app;

import java.util.*;

public class User {
	String user_name;
	String password;
	ArrayList<Ticket> history = new ArrayList<>();
	
	User(String user, String pass){
		this.user_name = user;
		this.password = pass;
	}
}
