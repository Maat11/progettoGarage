package dao.postgres;

import exception.PersonalException;
import properties.DataBaseConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import org.mindrot.jbcrypt.BCrypt;

import dao.UtenteDAO;
import dto.Utente;
import exception.PersonalException;

public class UtenteSqlDAO implements UtenteDAO{
	
	//MI SERVE PER L'INSERIMENTO DI UN UTENTE:
	public boolean inserisci(Utente u) throws PersonalException {
		String sql = "INSERT INTO garage.utente(username, Passw) "
				+ "values(?, ?) ";
		
		try (Connection conn = DataBaseConnection.getConnection(); 
    			PreparedStatement psmt = conn.prepareStatement(sql)) {
    		
				String hashedPassword = BCrypt.hashpw(u.getPassword(), BCrypt.gensalt());
				
				psmt.setString(1, u.getUsername());
				psmt.setString(2, hashedPassword);
                
           int x = psmt.executeUpdate();
           return x > 0;
    	}catch(SQLException e) {
    		throw new PersonalException("Impossibile registrate l'utente a causa di un errore tecnico.");
        }
	}
	
	public boolean accedi(String username, String password) throws PersonalException {
		String sql = "SELECT passw "
				+ "FROM garage.Utente "
				+ "WHERE username = ? ";
		
		try (Connection conn = DataBaseConnection.getConnection(); 
    			PreparedStatement psmt = conn.prepareStatement(sql)) {
    		
				psmt.setString(1, username);
				ResultSet rs = psmt.executeQuery();
                
				if(rs.next()) {
					String passHasDB = rs.getString("passw");
					// 2. CONFRONTA LA PASSWORD(IN HASH) CON LA PASSOWRD PRESA DAL DB(IN HASH) BCrypt.checkpw()
					boolean isPasswordCorrect = BCrypt.checkpw(password, passHasDB);
		            return isPasswordCorrect;
				}else {
					return false;
				}
    	}catch(SQLException e) {
    		throw new PersonalException("Impossibile accedere a causa di un errore tecnico.");
    	}
	}
	
}
