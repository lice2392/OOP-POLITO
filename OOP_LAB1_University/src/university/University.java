package university;

import java.util.Arrays;
import java.util.logging.Logger;

/**
 * This class represents a university education system.
 * 
 * It manages students and courses.
 *
 */
public class University {
	/** Attributes of the UNIVERSITY class. **/
	private String nome;
	private String rettore;
	
	protected Studente[] studenti;
	protected static final int MAX_STUDENTI = 1000;
	protected int idStudente=10000;
	protected int indexS=0;
	
	protected Corso[] corsi;
	protected static final int MAX_CORSI = 50;
	protected int idCorso=10;
	protected int indexC=0;
	
	private final static Logger logger = Logger.getLogger("University");
	
	
	/**
	 * Constructor
	 * @param name name of the university
	 */
	public University(String name){
		this.nome=name;
		this.studenti=new Studente[MAX_STUDENTI];
		this.corsi=new Corso[MAX_CORSI];
		
		// Example of logging
		logger.info("Creating extended university object");
	}
	
	
	/**
	 * Getter for the name of the university
	 * 
	 * @return name of university
	 */
	public String getName(){
		return this.nome;
	}
	
	
	/**
	 * Defines the rector for the university
	 * 
	 * @param first
	 * @param last
	 */
	public void setRector(String first, String last){
		this.rettore=first + " " + last;
	}
	
	
	/**
	 * Retrieves the rector of the university
	 * 
	 * @return name of the rector
	 */
	public String getRector(){
		return this.rettore;
	}
	
	
	/**
	 * Enrol a student in the university
	 * 
	 * @param first first name of the student
	 * @param last last name of the student
	 * 
	 * @return unique ID of the newly enrolled student or -1 if the array is full
	 */
	public int enroll(String first, String last){
		Studente s;
		
		//Checks if the array is not full
		if(this.indexS<MAX_STUDENTI) {
			s=new Studente(first, last, this.idStudente, this);
			this.studenti[this.indexS++]=s;
			this.idStudente++;
			logger.info("New student enrolled: " + s.getMatricola() + ", " + first + " " + last);
			return s.getMatricola();
		}
		System.out.println("Impossibile inserire un nuovo studente.");
		return -1;
	}
	
	
	/**
	 * Retrieves the information for a given student
	 * 
	 * @param id the ID of the student
	 * 
	 * @return information about the student or an error message if the given id is not valid
	 */
	public String student(int id){
		//Checks if the given id is valid
		if(id<10000 || id >= 10000 + this.indexS) {
			return "La matricola " + id + " non è valida.";
		}
		
		//The index in the array for a student with a given ID is obtained by subtracting 10000 from the ID
		int index=id-10000;
		
		Studente s=this.studenti[index];
		return s.getMatricola() + " " + s.getNome() + " " + s.getCognome();
	}
	
	
	/**
	 * Activates a new course with the given teacher
	 * 
	 * @param title title of the course
	 * @param teacher name of the teacher
	 * 
	 * @return the unique code assigned to the course or -1 if the array is full
	 */
	public int activate(String title, String teacher){
		Corso c;
		
		//Checks if the array is not full
		if(this.indexC<MAX_CORSI) {
			c=new Corso(title, teacher, this.idCorso, this);
			this.corsi[this.indexC++]=c;
			this.idCorso++;
			logger.info("New course activated: " + c.getIdCorso() + ", " + title + " " + teacher);
			return c.getIdCorso();
		}
		System.out.println("Impossibile inserire un nuovo corso.");
		return -1;
	}
	
	
	/**
	 * Retrieve the information for a given course.
	 * 
	 * The course information is formatted as a string containing 
	 * code, title, and teacher separated by commas, 
	 * e.g., {@code "10,Object Oriented Programming,James Gosling"}.
	 * 
	 * @param code unique code of the course
	 * 
	 * @return information about the course or null if the given course code is not valid
	 */
	public String course(int code){
		//Checks if the given code is valid
		if(code<10 || code >= 10 + this.indexC) {
			return "Il codice " + code + " non è valido.";
		}
		
		//The index in the array for a course with a given code is obtained by subtracting 10 from the code
		int index=code-10;
		
		Corso c=this.corsi[index];
		return c.getIdCorso()+ "," + c.getNomeCorso() + "," + c.getNomeDocente();
	}
	
	
	/**
	 * Register a student to attend a course
	 * @param studentID id of the student
	 * @param courseCode id of the course
	 */
	public void register(int studentID, int courseCode){
		//Checks if the given id student is valid
		if(studentID<10000 || studentID >= 10000 + this.indexS) {
			System.out.println("La matricola " + studentID + " non è valida.");
			return;
		}
		
		//Checks if the given course code is valid
		if(courseCode<10 || courseCode >= 10 + this.indexC) {
			System.out.println("Il codice " + courseCode + " non è valido.");
			return;
		}
		
		//The index in the array for a course with a given code is obtained by subtracting 10 from the code
		int indexC=courseCode-10;
		
		//The index in the array for a student with a given ID is obtained by subtracting 10000 from the ID
		int indexS=studentID-10000;
		
		Studente s=this.studenti[indexS];
		Corso c=this.corsi[indexC];
		
		//Checks if the course is full
		if(c.isCorsoFull()) {
			System.out.println("Impossibile iscrivere lo studente al corso, in quanto il corso ha raggiunto il numero massimo di iscritti.");
			return;
		}
		
		//Checks if the student's study plan is full
		if(s.isPianoStudiFull()) {
			System.out.println("Impossibile iscrivere lo studente al corso, in quanto lo studente ha raggiunto il numero massimo di corsi.");
			return;
		}

		//Checks if the student has already registered for the course
		if(c.isStudenteIscritto(studentID)) {
			System.out.println("Impossibile iscrivere lo studente al corso, in quanto lo studente è già iscritto.");
			return;
		}
		
		//Checks if the course is already part of the student's study plan
		if(s.isCorsoAppartieneAlPianoDiStudi(courseCode)) {
			System.out.println("Impossibile iscrivere lo studente al corso, in quanto il corso fa già parte del piano di studi dello studente.");
			return;
		}
		
		s.addCorso(c);
		c.addStudente(s);
		logger.info("Student " + studentID + " signed up for course " + courseCode);
	}
	
	
	/**
	 * Retrieve a list of attendees
	 * 
	 * @param courseCode unique id of the course
	 * @return list of attendees separated by "\n" or null if the given course id is not valid
	 */
	public String listAttendees(int courseCode){
		//Checks if the given course code is valid
		if(courseCode<10 || courseCode >= 10 + this.indexC) {
			return "Il codice " + courseCode + " non è valido.";
		}
		
		//The index in the array for a course with a given code is obtained by subtracting 10 from the code
		int indexC=courseCode-10;
				
		Corso c=this.corsi[indexC];
		return c.getListaIscritti();
	}

	
	/**
	 * Retrieves the study plan for a student.
	 * 
	 * The study plan is reported as a string having
	 * one course per line (i.e. separated by '\n').
	 * The courses are formatted as describe in method {@link #course}
	 * 
	 * @param studentID id of the student
	 * 
	 * @return the list of courses the student is registered for or null if the given student id is not valid
	 */
	public String studyPlan(int studentID){
		if(studentID<10000 || studentID >= 10000 + this.indexS) {
			return "La matricola " + studentID + " non è valida.";
		}
		
		//The index in the array for a student with a given ID is obtained by subtracting 10000 from the ID
		int indexS=studentID-10000;
		
		Studente s=this.studenti[indexS];
		return s.getListaCorsi();
	}
	
	
	/**
	 * records the grade (integer 0-30) for an exam can 
	 * 
	 * @param studentId the ID of the student
	 * @param courseID	course code 
	 * @param grade		grade ( 0-30)
	 */
	public void exam(int studentId, int courseID, int grade) {
		//Checks if the given id student is valid
		if(studentId<10000 || studentId >= 10000 + this.indexS) {
			System.out.println("La matricola " + studentId + " non è valida.");
			return;
		}
		
		//Checks if the given course code is valid
		if(courseID<10 || courseID >= 10 + this.indexC) {
			System.out.println("Il codice" + courseID + " non è valido.");
			return;
		}
		
		//Checks if the grade is valid
		if(grade < 0 || grade > 30){
			System.out.println("Il voto inserito non è valido.");
			return;
		}
		
		//The index in the array for a course with a given code is obtained by subtracting 10 from the code
		int indexC=courseID-10;
		
		//The index in the array for a student with a given ID is obtained by subtracting 10000 from the ID
		int indexS=studentId-10000;
		
		Studente s=this.studenti[indexS];
		Corso c=this.corsi[indexC];
		
		Esame e=new Esame(s, c, grade);
		s.addEsame(e);
		c.addEsame(e);
		
		logger.info("Student " + studentId + " took an exam in course " + courseID + " with grade " + grade);
	}
	
	
	/**
	 * Computes the average grade for a student and formats it as a string
	 * using the following format 
	 * 
	 * {@code "Student STUDENT_ID : AVG_GRADE"}. 
	 * 
	 * If the student has no exam recorded the method
	 * returns {@code "Student STUDENT_ID hasn't taken any exams"}.
	 * 
	 * @param studentId the ID of the student
	 * @return the average grade formatted as a string or null if the given student id is not valid
	 */
	public String studentAvg(int studentId) {
		//Checks if the given id student is valid
		if(studentId<10000 || studentId >= 10000 + this.indexS) {
			return "La matricola " + studentId + " non è valida.";
		}
		
		//The index in the array for a student with a given ID is obtained by subtracting 10000 from the ID
		int indexS=studentId-10000;
				
		Studente s=this.studenti[indexS];
		
		if(!s.haEsami()) {
			return "Student " + studentId + " hasn't taken any exams";
		}
		
		double media=s.getMedia();
		return "Student " + studentId + " : " + media;
	}
	
	
	/**
	 * Computes the average grades of all students that took the exam for a given course.
	 * 
	 * The format is the following: 
	 * {@code "The average for the course COURSE_TITLE is: COURSE_AVG"}.
	 * 
	 * If no student took the exam for that course it returns {@code "No student has taken the exam in COURSE_TITLE"}.
	 * 
	 * @param courseId	course code 
	 * @return the course average formatted as a string or null if the given course code is not valid
	 */
	public String courseAvg(int courseId) {
		//Checks if the given course code is valid
		if(courseId<10 || courseId >= 10 + this.indexC) {
			return "Il codice " + courseId + " non è valido.";
		}

		//The index in the array for a course with a given code is obtained by subtracting 10 from the code
		int indexC=courseId-10;
		
		Corso c=this.corsi[indexC];
		
		if(!c.haEsami()) {
			return "No student has taken the exam in " + c.getNomeCorso();
		}
		
		double media=c.getMedia();
		return "The average for the course " + c.getNomeCorso() + " is: " + media;
	}
	
	
	/**
	 * Retrieve information for the best students to award a price.
	 * 
	 * The students' score is evaluated as the average grade of the exams they've taken. 
	 * To take into account the number of exams taken and not only the grades, 
	 * a special bonus is assigned on top of the average grade: 
	 * the number of taken exams divided by the number of courses the student is enrolled to, multiplied by 10.
	 * The bonus is added to the exam average to compute the student score.
	 * 
	 * The method returns a string with the information about the three students with the highest score. 
	 * The students appear one per row (rows are terminated by a new-line character {@code '\n'}) 
	 * and each one of them is formatted as: {@code "STUDENT_FIRSTNAME STUDENT_LASTNAME : SCORE"}.
	 * 
	 * @return info of the best three students.
	 */
	public String topThreeStudents() {
		String bestStudents="";
		Studente s;
		Studente[]studentiOrdinati;
		int i;
		
		
		//If there are no students in the university
		if(this.indexS==0) {
			bestStudents+="Nessuno studente meritevole.";
			return bestStudents;
		}
		
		studentiOrdinati=Arrays.copyOf(this.studenti, this.indexS);
		Arrays.sort(studentiOrdinati);
		
		for(i=0; i<this.indexS && i<3; i++) {
			s=studentiOrdinati[i];
			if(s.haEsami()) {
				bestStudents+=s.getNome() + " " + s.getCognome() + " : " + s.getPunteggio() + "\n";
			}
		}
		
		//If there are no students who haven't taken any exams
		if(bestStudents.equals("")) {
			bestStudents+="Nessuno studente meritevole.";
		}
		return bestStudents;
	}
}
