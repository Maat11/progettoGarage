package dto;

public class Utente {
	private String username;
	private String password;
	
	
	public Utente(String user, String pass){
		this.username = user;
		this.password = pass;
	}


//GETTERS:
	public String getUsername() {
		return username;
	}
	public String getPassword() {
		return password;
	}

//SETTERS:
	public void setUsername(String username) {
		this.username = username;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
}
