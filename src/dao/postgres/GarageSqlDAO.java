package dao.postgres;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.GarageDAO;
import dto.Garage;
import dto.Utente;
import exception.PersonalException;
import properties.DataBaseConnection;

public class GarageSqlDAO implements GarageDAO{

	//SERVE PER CREARE UN GARAGE:
	@Override
	public boolean inserisci(Garage g, Utente u) throws PersonalException {
		String sql = "INSERT INTO garage.garage (username, Nome, Indirizzo, Dimensione, Piani, Numero_posti, Numero_ingressi, Numero_uscite) "
				+ "VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
		
		try (Connection conn = DataBaseConnection.getConnection(); 
    			PreparedStatement psmt = conn.prepareStatement(sql)) {
    		
				psmt.setString(1, u.getUsername());
				psmt.setString(2, g.getNome());
				psmt.setString(3, g.getIndirizzo());
				psmt.setDouble(4, g.getDimensione());
				psmt.setInt(5, g.getPiani());
				psmt.setInt(6, g.getNumPosti());
				psmt.setInt(7, g.getNumIngressi());
				psmt.setInt(8, g.getNumUscite());
                
           int x = psmt.executeUpdate();
           
           return x > 0;
    	}catch(SQLException e) {
    		throw new PersonalException("Errore nell'inserimento del garage a causa di un errore tacnico");
    	}
	}

	
}
