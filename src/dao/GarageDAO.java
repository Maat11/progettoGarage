package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import org.mindrot.jbcrypt.BCrypt;

import dto.Garage;
import dto.Utente;
import exception.PersonalException;

public interface GarageDAO{
	
	boolean inserisci(Garage g, Utente u) throws PersonalException;

	
	
}
