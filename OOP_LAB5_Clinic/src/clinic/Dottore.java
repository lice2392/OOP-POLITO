package clinic;
import java.util.*;

public class Dottore implements Comparable<Dottore>{
	/* Attributes of the DOTTORE class */
	private String nome;
	private String cognome;
	private String codFisc;
	private Integer numBadge;
	private String specializzazione;
	private Map<String, Paziente> pazienti;
	
	/**
	 * Constructor 
	 * 
	 * @param nome Doctor's name
	 * @param cognome Doctor's surname
	 * @param codFisc Doctor's social security number
	 * @param numBadge Doctor's badge number
	 * @param specializzazione Doctor's specialization 
	 */
	public Dottore(String nome, String cognome, String codFisc, Integer numBadge, String specializzazione) {
		this.nome = nome;
		this.cognome = cognome;
		this.codFisc = codFisc;
		this.numBadge = numBadge;
		this.specializzazione = specializzazione;
		this.pazienti=new HashMap<>();
	}

	
	/**
	 * Getter for the doctor's name
	 * 
	 * @return the doctor's name
	 */
	public String getNome() {
		return nome;
	}

	
	/**
	 * Getter for the doctor's surname
	 * 
	 * @return the doctor's surname
	 */
	public String getCognome() {
		return cognome;
	}

	
	/**
	 * Getter for the doctor's social security number 
	 * 
	 * @return the doctor's social security number 
	 */
	public String getCodFisc() {
		return codFisc;
	}

	
	/**
	 * Getter for the doctor's badge number
	 * 
	 * @return the doctor's badge number
	 */
	public Integer getNumBadge() {
		return numBadge;
	}

	
	/**
	 * Getter for the doctor's specialization
	 * 
	 * @return the doctor's specialization
	 */
	public String getSpecializzazione() {
		return specializzazione;
	}
	
	
	/**
	 * The doctor textual representation is a string with the format "<Last> <First> (<SSN>) [<ID>]: <Specialization>"
	 */
	public String toString() {
		return this.cognome + " " + this.nome + " (" + this.codFisc + ") [" + this.numBadge + "]: " + this.specializzazione;
	}
	
	
	/**
	 * Assigns a patient to the doctor
	 * 
	 * @param p the patient object to be assigned to the doctor
	 */
	public void addPatient(Paziente p) {
		this.pazienti.put(p.getCodFisc(), p);
		return;
	}
	
	
	/**
	 * Removes a patient from the doctor's patient list 
	 * 
	 * @param p the patient object to remove
	 */
	public void deletePatient(Paziente p) {
		if(this.pazienti.containsKey(p.getCodFisc())) {
			this.pazienti.remove(p.getCodFisc());
		}
		return;
	}
	
	
	/**
	 * Retrieves the collection of patients assigned to the doctor
	 * 
	 * @return the collection of patients assigned to the doctor
	 */
	public Collection<Paziente> getPazienti(){
		return this.pazienti.values();
	}


	@Override
	public int compareTo(Dottore o) {
		if(this.cognome.equals(o.cognome)) {
			return this.cognome.compareTo(o.cognome);
		}
		return this.cognome.compareTo(o.cognome);
	}
	
}