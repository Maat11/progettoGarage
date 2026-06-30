package dao.postgres;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.TariffarioDAO;
import dto.Tariffario;
import exception.PersonalException;
import properties.DataBaseConnection;

public class TariffarioSqlDAO implements TariffarioDAO{

	//SERVE PER CREARE IL TARIFFARIO:
	@Override
	public boolean Crea(Tariffario t) throws PersonalException {
		String sql = "INSERT INTO garage.Tariffario (Nome, prezzo_annuale, prezzo_mensile, prezzo_giornaliero, prezzo_ora)";
		
		try (Connection conn = DataBaseConnection.getConnection(); 
    			PreparedStatement psmt = conn.prepareStatement(sql)) {
    		
				psmt.setString(1, t.getNome());
				psmt.setDouble(2, t.getPrezzoAnnuale());
				psmt.setDouble(3, t.getPrezzoMensile());
				psmt.setDouble(4, t.getPrezzoGiornaliero());
				psmt.setDouble(5, t.getPrezzoOra());
                
           int x = psmt.executeUpdate();
           
           return x > 0;
    	}catch(SQLException e) {
    		throw new PersonalException("Errore nella creazione di un tariffario a causa di un errore");
    	}
	}

	@Override
	public boolean modifica(Tariffario tMod) throws PersonalException {
		//GLI PASSI IL TARIFFARIO MODIFICATO
		// TODO Auto-generated method stub
		return false;
	}
	
	

}
