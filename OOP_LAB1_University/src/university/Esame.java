package university;

public class Esame {
	/** Attributes of the ESAME class. **/
	private Studente studente;
	private Corso corso;
	private int voto;
	
	/**
	 * Constructor
	 * 
	 * @param studente the student object who took the exam
	 * @param corso the course whose exam was taken
	 * @param voto the exam grade
	 */
	public Esame(Studente studente, Corso corso, int voto) {
		super();
		this.studente = studente;
		this.corso = corso;
		this.voto = voto;
	}

	
	/**
	 * Getter for the student object who took the exam
	 * 
	 * @return the student object who took the exam
	 */
	public Studente getStudente() {
		return studente;
	}

	
	/**
	 * Getter for the course whose exam was taken
	 * 
	 * @return the course whose exam was taken
	 */
	public Corso getCorso() {
		return corso;
	}

	
	/**
	 * Getter for the exam grade
	 * 
	 * @return the exam grade
	 */
	public int getVoto() {
		return voto;
	}
	
	
}
