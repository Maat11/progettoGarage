package controller;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import dao.GarageDAO;
import dao.UtenteDAO;
import dao.postgres.GarageSqlDAO;
import dao.postgres.UtenteSqlDAO;
import dto.Garage;
import dto.Utente;
import exception.PersonalException;
import gui.FinestraCreaOModificaTariffario;
import gui.HomePage;
import gui.PaginaPrincipale;
import gui.PaginaRegistrazioneGarage;
import gui.PaginaRegistrazioneUtente;

public class Controller {
	
//	CLASSI:
	private UtenteDAO utenteDAO = new UtenteSqlDAO();
	private GarageDAO garageDAO = new GarageSqlDAO();

//	PAGINE:
	public PaginaRegistrazioneUtente paginaRegistrazioneUtente;
	public PaginaRegistrazioneGarage paginaRegistrazioneGarage;
	public HomePage homePage;
	public PaginaPrincipale paginaPrincipale;
	
//	FINESTRE:
	private FinestraCreaOModificaTariffario finestraCreaOModificaTariffario;
	
	//MAIN:
	public static void main(String[] args) throws SQLException {
		Controller theController = new Controller();
	}
	
	//COSTRUTTORE DEL CONTROLLER:
	public Controller(){
		paginaregistraUtente();
//			homePage = new HomePage(this);
//			homePage.setVisible(true);
	}
	
	//SERVE PER ANDARE ALLA PAGINA PER REGISTRARE L'UTENTE: (SERVE PER FARE LA REGISTRAZIONE LA PRIMA VOLTA)
	private void paginaregistraUtente() {
		paginaRegistrazioneUtente = new PaginaRegistrazioneUtente(this);
		paginaRegistrazioneUtente.setVisible(true);
	}
	
	//SERVE PER ANDARE DALLA PAGINA REGISTRA UTENTE ALLA PAGINA PER REGISTRARE IL GARAGE ASSOCIANDOLO ALL'UTENTE CHE SI E' CREATO:
	public void fromPaginaRegsitraUtenteToPaginaRegistraGarage(Utente u) {
		paginaRegistrazioneUtente.setVisible(false);
		
		paginaRegistrazioneGarage = new PaginaRegistrazioneGarage(this, u);
		paginaRegistrazioneGarage.setVisible(true);
	}
	
	//SERVE PER LA REGISTRAZIONE DI UN UTENTE:
	public boolean creaUtente(Utente u) {
		try {
			return utenteDAO.inserisci(u);
		} catch (PersonalException e) {
			JOptionPane.showMessageDialog(null, "Errore tecnico nella creazione dell'utente");
			return false;
		}
	}
	
	//SERVE PER CREARE UN GARAGE:
	public boolean registraGarage(Garage garage, Utente utente) {
		try {
			return garageDAO.inserisci(garage, utente);
		}catch (PersonalException ex) {
			JOptionPane.showMessageDialog(null, "Errore tecnico nella registrazione del garage");
			return false;
		}
	}
	
	//SERVE PER ACCEDERE:
	public boolean accedi(String nome, String password) {
		try {
			return utenteDAO.accedi(nome, password);
		} catch (PersonalException e) {
			JOptionPane.showMessageDialog(null, "Errore tecnico per l'accesso");
			return false;
		}
	}
	
	//ACCESSO ALLA PAGINA PRINCIPALE
	public void accediAllaPaginaPrincipale() {
		paginaPrincipale = new PaginaPrincipale(this);
		paginaPrincipale.setVisible(true);
	}
	
	public void goToFinestraCreaOModificaTariffario(int typeWindow) {
		finestraCreaOModificaTariffario = new FinestraCreaOModificaTariffario(this, typeWindow);
		finestraCreaOModificaTariffario.setVisible(true);
	}
	
}
