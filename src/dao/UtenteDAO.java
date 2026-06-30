package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

import org.mindrot.jbcrypt.BCrypt;

import dto.Utente;
import exception.PersonalException;

public interface UtenteDAO {

	boolean inserisci(Utente u) throws PersonalException;
	
	boolean accedi(String username, String password) throws PersonalException;
	
	
}
