package dto;

public class Garage {
	private String nome;
	private String indirizzo;
	private double dimensione;
	private int piani;
	private int numPosti;
	private int numIngressi;
	private int numUscite;

	
	public Garage(String nome, String indirizzo, double dim, int piani, int numPosti, int numIngressi, int numUscite){
		this.nome = nome;
		this.indirizzo = indirizzo;
		this.dimensione = dim;
		this.piani = piani;
		this.numPosti = numPosti;
		this.numIngressi = numIngressi;
		this.numUscite = numUscite;
	}

//SEETTERS:
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setIndirizzo(String indirizzo) {
		this.indirizzo = indirizzo;
	}
	public void setDimensione(double dimensione) {
		this.dimensione = dimensione;
	}
	public void setPiani(int piani) {
		this.piani = piani;
	}
	public void setNumPosti(int numPost) {
		this.numPosti = numPost;
	}
	public void setNumIngressi(int numIngressi) {
		this.numIngressi = numIngressi;
	}
	public void setNumUscite(int numUscite) {
		this.numUscite = numUscite;
	}

//GETTERS:
	public String getNome() {
		return nome;
	}
	public String getIndirizzo() {
		return indirizzo;
	}
	public double getDimensione() {
		return dimensione;
	}
	public int getPiani() {
		return piani;
	}
	public int getNumPosti() {
		return numPosti;
	}
	public int getNumIngressi() {
		return numIngressi;
	}
	public int getNumUscite() {
		return numUscite;
	}
	
}
