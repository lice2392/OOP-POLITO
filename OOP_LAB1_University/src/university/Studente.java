package university;

public class Studente implements Comparable <Studente>{
	/** Attributes of the STUDENTE class. **/
	private String nome;
	private String cognome;
	private int matricola;
	private University uni;
	
	private Corso[] corsi;
	private static final int MAX_CORSI= 25;
	private int indexC=0;
	
	
	private Esame[] esami;
	private int indexE=0;
	
	/**
	 * Constructor
	 * @param nome name of the student
	 * @param cognome surname of the student
	 * @param matricola id number of the student
	 * @param uni university attended by the student
	 */
	public Studente(String nome, String cognome, int matricola, University uni) {
		super();
		this.nome = nome;
		this.cognome = cognome;
		this.matricola = matricola;
		this.uni=uni;
		this.corsi=new Corso[MAX_CORSI];
		this.esami=new Esame[MAX_CORSI];
	}

	
	/**
	 * Getter for the name of the student
	 * 
	 * @return name of the student
	 */
	public String getNome() {
		return nome;
	}

	
	/**
	 * Getter for the surname of the student
	 * 
	 * @return surname of the student
	 */
	public String getCognome() {
		return cognome;
	}

	
	/**
	 * Getter for the id number of the student
	 * 
	 * @return id number of the student
	 */
	public int getMatricola() {
		return matricola;
	}
	
	
	/**
	 * Checks if the student's study plan is full
	 * 
	 * @return true if the student's study plan is full, false otherwise
	 */
	public Boolean isPianoStudiFull() {
		return this.indexC==MAX_CORSI;
	}
	
	
	/**
	 * Adds a course to the student's study plan
	 *
	 * @param course the course object to add to the student's study plan
	 */
	public void addCorso(Corso course) {
		this.corsi[this.indexC++]=course;
	}
	
	
	/**
	 * Getter for the list of the courses added to the student's study plan
	 * 
	 * @return a list of courses belonging to the student's study plan, with one course per line. Each line is formatted according to the 
	 *         {@link University#course(int)} method of the University class.
	 */
	public String getListaCorsi() {
		String courses="";
		Corso c;
		int i;
		
		for(i=0; i<this.indexC; i++) {
			c=this.corsi[i];
			courses = courses + this.uni.course(c.getIdCorso()) + "\n";
		}
		return courses;
	}
	
	
	/**
	 * Checks if a course is already part of the student's study plan
	 * 
	 * @param courseCode code of a course
	 * @return true if course is already part of the student's study plane, false otherwise
	 */
	public Boolean isCorsoAppartieneAlPianoDiStudi(int courseCode) {
		int i;
		Corso c;
		
		for(i=0; i<this.indexC; i++) {
			c=this.corsi[i];
			if(c.getIdCorso()==courseCode) {
				return true;
			}
		}
		return false;
	}
	
	
	/**
	 * Adds an exam taken by the student
	 *
	 * @param exam the exam taken by the student
	 */
	public void addEsame(Esame exam) {
		this.esami[this.indexE++]=exam;
	}
	
	
	/**
	 * Checks if the student has taken at least one exam
	 * 
	 * @return true if the student has taken at least one exam, false otherwise
	 */
	public Boolean haEsami() {
		return this.indexE>0;
	}
	
	
	/**
	 * Getter for average grade for the student
	 * 
	 * @return average grade for a student
	 */
	public double getMedia() {
		int i;
		Esame e;
		int somma=0;
		
		for(i=0; i<this.indexE; i++) {
			e=this.esami[i];
			somma+=e.getVoto();
		}
		
		return (double)somma/(double)this.indexE;
	}
	
	
	/**
	 * Getter for the students' score
	 * 
	 * @return the students' score, that is evaluated as the sum between the average grade of the exams they've taken and a bonus 
	 *         (the number of taken exams divided by the number of courses the student is enrolled to, multiplied by 10 is added).
	 */
	public double getPunteggio() {
		double media, bonus;
		
		if(!this.haEsami()) {
			return -1;
		}
		
		media=this.getMedia();
		bonus=((double)this.indexE/(double)this.indexC)*10;
		return media+bonus;
	}


	@Override
	public int compareTo(Studente s) {
		return Double.compare(s.getPunteggio(), this.getPunteggio());
	}
}
