package dto;

public class Tariffario {
	private int idGarage;
	private int idTariffario;
	private String nome;
	private double prezzoAnnuale;
	private double prezzoMensile;
	private double prezzoGiornaliero;
	private double prezzoOra;
	private java.sql.Date dataUltimaModifica;
	
	public Tariffario(String nome, double prezzoAnnuale, double prezzoMensile, double prezzoGiornaliero, double prezzoOra){
		this.nome = nome;		
		this.prezzoAnnuale = prezzoAnnuale;
		this.prezzoMensile = prezzoMensile;
		this.prezzoGiornaliero = prezzoGiornaliero;
		this.prezzoOra = prezzoOra;
	}

//GETTERS: 
	public int getIdGarage() {
		return idGarage;
	}
	public int getIdTariffario() {
		return idTariffario;
	}
	public String getNome() {
		return nome;
	}
	public double getPrezzoAnnuale() {
		return prezzoAnnuale;
	}
	public double getPrezzoMensile() {
		return prezzoMensile;
	}
	public double getPrezzoGiornaliero() {
		return prezzoGiornaliero;
	}
	public double getPrezzoOra() {
		return prezzoOra;
	}
	public java.sql.Date getDataUltimaModifica() {
		return dataUltimaModifica;
	}
	
//SETTERS:
	public void setIdGarage(int idGarage) {
		this.idGarage = idGarage;
	}
	public void setIdTariffario(int idTariffario) {
		this.idTariffario = idTariffario;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setPrezzoAnnuale(double prezzoAnnuale) {
		this.prezzoAnnuale = prezzoAnnuale;
	}
	public void setPrezzoMensile(double prezzoMensile) {
		this.prezzoMensile = prezzoMensile;
	}
	public void setPrezzoGiornaliero(double prezzoGiornaliero) {
		this.prezzoGiornaliero = prezzoGiornaliero;
	}
	public void setPrezzoOra(double prezzoOra) {
		this.prezzoOra = prezzoOra;
	}
	public void setDataUltimaModifica(java.sql.Date dataUltimaModifica) {
		this.dataUltimaModifica = dataUltimaModifica;
	}
	

	
	
}
