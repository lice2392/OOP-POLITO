package university;

public class Corso {
	/** Attributes of the MATERIA class. **/
	private String nomeCorso;
	private String nomeDocente;
	private int idCorso;
	
	private University uni;
	
	private Studente[] studenti;
	private static final int MAX_STUDENTI = 100;
	private int indexS=0;
	
	private Esame[] esami;
	private int indexE=0;
	
	/**
	 * Constructor
	 * @param nomeCorso name of the course
	 * @param nomeDocente name of the teacher
	 * @param idCorso id number of the course
	 * @param uni university where the course is taught
	 */
	public Corso(String nomeCorso, String nomeDocente, int idCorso, University uni) {
		super();
		this.nomeCorso = nomeCorso;
		this.nomeDocente = nomeDocente;
		this.idCorso = idCorso;
		this.uni=uni;
		this.studenti=new Studente[MAX_STUDENTI];
		this.esami=new Esame[MAX_STUDENTI];
	}
	
	
	/**
	 * Getter for the name of the course
	 * 
	 * @return name of the course
	 */
	public String getNomeCorso() {
		return nomeCorso;
	}


	/**
	 * Getter for the name of the teacher
	 * 
	 * @return surname of the teacher
	 */
	public String getNomeDocente() {
		return nomeDocente;
	}

	
	/**
	 * Getter for the id number of the course
	 * 
	 * @return id number of the course
	 */
	public int getIdCorso() {
		return idCorso;
	}
	
	
	/**
	 * Checks if the course is full 
	 * 
	 * @return true if the course if full, false otherwise
	 */
	public Boolean isCorsoFull() {
		return this.indexS==MAX_STUDENTI;
	}
	
	
	/**
	 * Adds a student to the course.
	 *
	 * @param student the student object to add to the course
	 */
	public void addStudente(Studente student) {
		this.studenti[this.indexS++]=student;
	}
	
	
	/**
	 * Getter for the list of the students registered for the course
	 * 
	 * @return a list of students attending the course, with one student per line. Each line is formatted according to the {@link University#student(int)} 
	 *         method of the University class.
	 */
	public String getListaIscritti() {
		String students="";
		Studente s;
		int i;
		
		for(i=0; i<this.indexS; i++) {
			s=this.studenti[i];
			students = students + this.uni.student(s.getMatricola()) + "\n";
		}
		return students;
	}
	
	
	/**
	 * Checks if a student has already registered for a course
	 * 
	 * @param studentID ID of a student
	 * @return true if the students has already registered for the course, false otherwise
	 */
	public Boolean isStudenteIscritto(int studentID) {
		int i;
		Studente s;
		
		for(i=0; i<this.indexS; i++) {
			s=this.studenti[i];
			if(s.getMatricola()==studentID) {
				return true;
			}
		}
		return false;
	}
	
	
	/**
	 * Adds an exam taken by a student for the course
	 *
	 * @param exam the exam taken by a student for the course
	 */
	public void addEsame(Esame exam) {
		this.esami[this.indexE++]=exam;
	}
	
	
	/**
	 * Checks if at least one student has taken the exam for this course
	 * 
	 * @return true if at least one student has taken the exam for this course, false otherwise
	 */
	public Boolean haEsami() {
		return this.indexE>0;
	}
	
	
	/**
	 * Getter for average grades of all students that took the exam for this course
	 * 
	 * @return average grades of all students that took the exam for this course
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
}
