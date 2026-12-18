package clinic;

public class Paziente {
	/* Attributes of the PAZIENTE class */
	private String nome;
	private String cognome;
	private String codFisc;
	private Dottore dottore;
	
	/**
	 * Constructor
	 * 
	 * @param nome patient's name
	 * @param cognome patient's surname
	 * @param codFisc patient's social security number
	 */
	public Paziente(String nome, String cognome, String codFisc) {
		this.nome = nome;
		this.cognome = cognome;
		this.codFisc = codFisc;
	}


	/**
	 * Getter for the patient's name
	 * 
	 * @return the patient's name
	 */
	public String getNome() {
		return nome;
	}


	/**
	 * Getter for the patient's surname
	 * 
	 * @return the patient's surname
	 */
	public String getCognome() {
		return cognome;
	}


	/**
	 * Getter for the patient's social security number
	 * 
	 * @return the patient's social security number
	 */
	public String getCodFisc() {
		return codFisc;
	}
	
	
	/**
	 * The patient textual representation is a string with the format "<Last> <First> (<SSN>)"
	 */
	public String toString() {
		return this.cognome + " " + this.nome + " (" + this.codFisc + ")";
	}
	
	
	/**
	 * Assigns a doctor to the patient
	 * 
	 * @param d the doctor object to be assigned to the patient
	 */
	public void setDoctor(Dottore d) {
		this.dottore=d;
		return;
	}
	
	
	/**
	 * Getter for the doctor assigned to the patient
	 * 
	 * @return the doctor object assigned to the patient
	 */
	public Dottore getDoctor() {
		return this.dottore;
	}

}
