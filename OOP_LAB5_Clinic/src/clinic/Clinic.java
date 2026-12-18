package clinic;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;
import java.io.Reader;
import java.util.Collection;
import java.util.stream.Collectors;


/**
 * Represents a clinic with patients and doctors.
 * 
 */
public class Clinic {
	/* Attributes of the CLINIC class */
	private Map<String, Paziente> pazienti=new HashMap<>();
	private Map<Integer, Dottore> dottori=new HashMap<>();
	
	/**
	 * Add a new clinic patient.
	 * 
	 * @param first first name of the patient
	 * @param last last name of the patient
	 * @param ssn SSN number of the patient
	 */
	public void addPatient(String first, String last, String ssn) {
		// Creates and adds the new patient if it does not exist 
   		if(!this.pazienti.containsKey(ssn)) {
   			Paziente p = new Paziente(first, last, ssn);
   			this.pazienti.put(ssn, p);
   		}
 	}


	/**
	 * Retrieves a patient information
	 * 
	 * @param ssn SSN of the patient
	 * @return the object representing the patient
	 * @throws NoSuchPatient in case of no patient with matching SSN
	 */
	public String getPatient(String ssn) throws NoSuchPatient {
		// Throws the NoSuchPatient exception if the patient does not exist 
		if(!this.pazienti.containsKey(ssn)) {
			throw new NoSuchPatient();
		}
   		return this.pazienti.get(ssn).toString();
	}

	
	/**
	 * Add a new doctor working at the clinic
	 * 
	 * @param first first name of the doctor
	 * @param last last name of the doctor
	 * @param ssn SSN number of the doctor
	 * @param docID unique ID of the doctor
	 * @param specialization doctor's specialization
	 */
	public void addDoctor(String first, String last, String ssn, int docID, String specialization) {
		// Creates and adds the new doctor if it does not exist 
   		if(!this.dottori.containsKey(docID)) {
   			Dottore d=new Dottore(first, last, ssn, docID, specialization);
   			this.dottori.put(docID, d);
   			//A doctor is also a patient
   			this.addPatient(first, last, ssn);
   		}
	}

	
	/**
	 * Retrieves information about a doctor
	 * 
	 * @param docID ID of the doctor
	 * @return object with information about the doctor
	 * @throws NoSuchDoctor in case no doctor exists with a matching ID
	 */
	public String getDoctor(int docID) throws NoSuchDoctor {
		// Throws the NoSuchDcotor exception if the doctor does not exist 
		if(!this.dottori.containsKey(docID)) {
			throw new NoSuchDoctor();
		}
		return this.dottori.get(docID).toString();
	}
	
	
	/**
	 * Assign a given doctor to a patient
	 * 
	 * @param ssn SSN of the patient
	 * @param docID ID of the doctor
	 * @throws NoSuchPatient in case of not patient with matching SSN
	 * @throws NoSuchDoctor in case no doctor exists with a matching ID
	 */
	public void assignPatientToDoctor(String ssn, int docID) throws NoSuchPatient, NoSuchDoctor {
		// Throws the NoSuchDcotor exception if the doctor does not exist 
		if(!this.dottori.containsKey(docID)) {
			throw new NoSuchDoctor();
		}
		// Throws the NoSuchPatient exception if the patient does not exist 
		if(!this.pazienti.containsKey(ssn)) {
			throw new NoSuchPatient();
		}
		
		Paziente p=this.pazienti.get(ssn);
		Dottore d=this.dottori.get(docID);
		
		//Assigns the doctor to the patient and adds the patient to the doctor's list of patients if the doctor and the patient are not the same person
		if(!p.getCodFisc().equals(d.getCodFisc())) {
			
			// Removes the patient from the doctor's patient list, if the patient has an assigned doctor
			if(p.getDoctor()!=null) {
				p.getDoctor().deletePatient(p);
			}
			p.setDoctor(d);
			d.addPatient(p);
		}
	}

	
	/**
	 * Retrieves the id of the doctor assigned to a given patient.
	 * 
	 * @param ssn SSN of the patient
	 * @return id of the doctor
	 * @throws NoSuchPatient in case of not patient with matching SSN
	 * @throws NoSuchDoctor in case no doctor has been assigned to the patient
	 */
	public int getAssignedDoctor(String ssn) throws NoSuchPatient, NoSuchDoctor {
		// Throws the NoSuchPatient exception if the patient does not exist 
		if(!this.pazienti.containsKey(ssn)) {
			throw new NoSuchPatient();
		}
		
		Paziente p = this.pazienti.get(ssn);
		
		// Throws the NoSuchDoctor exception if the patient in not assigned to any doctor
		if(p.getDoctor()==null) {
			throw new NoSuchDoctor();
		}
		return p.getDoctor().getNumBadge();
	}
	
	
	/**
	 * Retrieves the patients assigned to a doctor
	 * 
	 * @param id ID of the doctor
	 * @return collection of patient SSNs
	 * @throws NoSuchDoctor in case the {@code id} does not match any doctor 
	 */
	public Collection<String> getAssignedPatients(int id) throws NoSuchDoctor {
		// Throws the NoSuchDcotor exception if the doctor does not exist 
		if(!this.dottori.containsKey(id)) {
			throw new NoSuchDoctor();
		}
		
		Dottore d=this.dottori.get(id);
		
		return d.getPazienti().stream().map(p->p.getCodFisc()).collect(Collectors.toList());
	}
	
	
	/**
	 * Loads data about doctors and patients from the given stream.
	 * <p>
	 * The text file is organized by rows, each row contains info about
	 * either a patient or a doctor.</p>
	 * <p>
	 * Rows containing a patient's info begin with letter {@code "P"} followed by first name,
	 * last name, and SSN. Rows containing doctor's info start with letter {@code "M"},
	 * followed by badge ID, first name, last name, SSN, and speciality.<br>
	 * The elements on a line are separated by the {@code ';'} character possibly
	 * surrounded by spaces that should be ignored.</p>
	 * <p>
	 * In case of error in the data present on a given row, the method should be able
	 * to ignore the row and skip to the next one.<br>

	 * 
	 * @param reader reader linked to the file to be read
	 * @throws IOException in case of IO error
	 */
	public int loadData(Reader reader) throws IOException {
   		List<String> righe;
   		String[] parti;
   		String identificatore;
   		String nomeP, cognomeP, codFiscP;
   		String nomeD, cognomeD, codFiscD, badgeD, specializzazione;
   		Integer numRigheLette=0, numBadge;
   		
   		// Reads all the lines of a text file
		try (BufferedReader in = new BufferedReader(reader)) {
			righe= in.lines().collect(Collectors.toList());
		} catch (IOException e) {
			throw e;
		}
		
		// Processes each line of the file separately
		for(String riga: righe) {
			// Splits the line into fields using ';' as separator
			parti=riga.split(";");
			
			// Reads and removes any leading or trailing spaces from the identifier
			identificatore=parti[0].strip();
			
			 // Ignores lines whose identifier is neither "P" nor "M"
			if(!identificatore.equals("M") && !identificatore.equals("P")) {
				continue;
			}
			
			// Processes a patient row
			if(identificatore.equals("P")) {
				// A patient row must contain exactly four fields (name, surname and SSN)
				if(parti.length!=4) {
					continue;
				}
				
				// Extracts the patient's information and removes surrounding spaces
				nomeP=parti[1].strip();
				cognomeP=parti[2].strip();
				codFiscP=parti[3].strip();
				
				// Ignores the row if at least one required field is empty
				if(nomeP.isBlank() || cognomeP.isBlank() || codFiscP.isBlank()) {
					continue;
				}
				
				// Adds the patient to the clinic
				this.addPatient(nomeP, cognomeP, codFiscP);
				
				// Increases the number of successfully processed rows
				numRigheLette++;
			}
			
			// Processes a doctor row
			else if(identificatore.equals("M")) {
				// A doctor row must contain exactly six field (badge number, name, surname, SSN and specialization)
				if(parti.length!=6) {
					continue;
				}
				
				// Extracts the doctor's information and removes surrounding spaces
				badgeD=parti[1].strip();
				nomeD=parti[2].strip();
				cognomeD=parti[3].strip();
				codFiscD=parti[4].strip();
				specializzazione=parti[5].strip();
				
				// Ignores the row if at least one required field is empty
				if(nomeD.isBlank() || cognomeD.isBlank() || codFiscD.isBlank() || badgeD.isBlank() || specializzazione.isBlank()) {
					continue;
				}
				
				// Converts the badge ID into an integer
	            // If the conversion fails, the current row is ignored
				try {
					numBadge=Integer.parseInt(badgeD);
				}catch (NumberFormatException e){
					continue;
				}
				
				// Adds the doctor to the clinic
				this.addDoctor(nomeD, cognomeD, codFiscD, numBadge, specializzazione);
				
				// Increases the number of successfully processed rows
				numRigheLette++;
			}
		}
		 // Returns the total number of correctly processed row
		return numRigheLette;
	}


	/**
	 * Loads data about doctors and patients from the given stream.
	 * <p>
	 * The text file is organized by rows, each row contains info about
	 * either a patient or a doctor.</p>
	 * <p>
	 * Rows containing a patient's info begin with letter {@code "P"} followed by first name,
	 * last name, and SSN. Rows containing doctor's info start with letter {@code "M"},
	 * followed by badge ID, first name, last name, SSN, and speciality.<br>
	 * The elements on a line are separated by the {@code ';'} character possibly
	 * surrounded by spaces that should be ignored.</p>
	 * <p>
	 * In case of error in the data present on a given row, the method calls the
	 * {@link ErrorListener#offending} method passing the line itself,
	 * ignores the row, and skip to the next one.<br>
	 * 
	 * @param reader reader linked to the file to be read
	 * @param listener listener used for wrong line notifications
	 * @throws IOException in case of IO error
	 */
	public int loadData(Reader reader, ErrorListener listener) throws IOException {
		List<String> righe;
   		String[] parti;
   		String identificatore;
   		String nomeP, cognomeP, codFiscP;
   		String nomeD, cognomeD, codFiscD, badgeD, specializzazione;
   		Integer numRigheLette=0, numBadge, numRiga=0;
   		
   		// Reads all the lines of a text file
		try (BufferedReader in = new BufferedReader(reader)) {
			righe= in.lines().collect(Collectors.toList());
		} catch (IOException e) {
			throw e;
		}
		
		// Processes each line of the file separately
		for(String riga: righe) {
			numRiga++;
			// Splits the line into fields using ';' as separator
			parti=riga.split(";");
			
			// Reads and removes any leading or trailing spaces from the identifier
			identificatore=parti[0].strip();
			
			 // Ignores lines whose identifier is neither "P" nor "M"
			if(!identificatore.equals("M") && !identificatore.equals("P")) {
				listener.offending(numRiga, riga);
				continue;
			}
			
			// Processes a patient row
			if(identificatore.equals("P")) {
				// A patient row must contain exactly four fields ("P", name, surname and SSN)
				if(parti.length!=4) {
					listener.offending(numRiga, riga);
					continue;
				}
				
				// Extracts the patient's information and removes surrounding spaces
				nomeP=parti[1].strip();
				cognomeP=parti[2].strip();
				codFiscP=parti[3].strip();
				
				// Ignores the row if at least one required field is empty
				if(nomeP.isBlank() || cognomeP.isBlank() || codFiscP.isBlank()) {
					listener.offending(numRiga, riga);
					continue;
				}
				
				// Adds the patient to the clinic
				this.addPatient(nomeP, cognomeP, codFiscP);
				
				// Increases the number of successfully processed rows
				numRigheLette++;
			}
			
			// Processes a doctor row
			else if(identificatore.equals("M")) {
				// A doctor row must contain exactly six field ("M", badge number, name, surname, SSN and specialization)
				if(parti.length!=6) {
					listener.offending(numRiga, riga);
					continue;
				}
				
				// Extracts the doctor's information and removes surrounding spaces
				badgeD=parti[1].strip();
				nomeD=parti[2].strip();
				cognomeD=parti[3].strip();
				codFiscD=parti[4].strip();
				specializzazione=parti[5].strip();
				
				// Ignores the row if at least one required field is empty
				if(nomeD.isBlank() || cognomeD.isBlank() || codFiscD.isBlank() || badgeD.isBlank() || specializzazione.isBlank()) {
					listener.offending(numRiga, riga);
					continue;
				}
				
				// Converts the badge ID into an integer
	            // If the conversion fails, the current row is ignored
				try {
					numBadge=Integer.parseInt(badgeD);
				}catch (NumberFormatException e){
					listener.offending(numRiga, riga);
					continue;
				}
				
				// Adds the doctor to the clinic
				this.addDoctor(nomeD, cognomeD, codFiscD, numBadge, specializzazione);
				
				// Increases the number of successfully processed rows
				numRigheLette++;
			}
		}
		 // Returns the total number of correctly processed row
		return numRigheLette;
	}
	
	
	/**
	 * Retrieves the collection of doctors that have no patient at all.
	 * The doctors are returned sorted in alphabetical order
	 * 
	 * @return the collection of doctors' ids
	 */
	public Collection<Integer> idleDoctors(){
		  return this.dottori.values().stream().filter(d->d.getPazienti().size()==0).sorted().map(d->d.getNumBadge()).collect(Collectors.toList());
	}

	
	/**
	 * Retrieves the collection of doctors having a number of patients larger than the average.
	 * 
	 * @return  the collection of doctors' ids
	 */
	public Collection<Integer> busyDoctors(){
   		int sommaPazienti;
   		double media;
   		
   		//Calculates the average number of patients asas the ratio between the total number of patients assigned to a doctor and the total number of doctors
   		sommaPazienti=(int)this.pazienti.values().stream().filter(p->p.getDoctor()!=null).count();
   		media=(double)sommaPazienti/(double)this.dottori.size();
   		
		return this.dottori.values().stream().filter(d->d.getPazienti().size()>media).map(d->d.getNumBadge()).collect(Collectors.toList());
	}

	
	/**
	 * Retrieves the information about doctors and relative number of assigned patients.
	 * <p>
	 * The method returns list of strings formatted as "{@code ### : ID SURNAME NAME}" where {@code ###}
	 * represent the number of patients (printed on three characters).
	 * <p>
	 * The list is sorted by decreasing number of patients.
	 * 
	 * @return the collection of strings with information about doctors and patients count
	 */
	public Collection<String> doctorsByNumPatients(){
		return this.dottori.values()
				           .stream()
				           .sorted(Comparator.comparingInt((Dottore d)->d.getPazienti().size()).reversed())
				           .map(d-> String.format("%3d", d.getPazienti().size()) + " : " + d.getNumBadge() + " " + d.getNome() + " " + d.getCognome())
				           .collect(Collectors.toList());
	}

	
	/**
	 * Retrieves the number of patients per (their doctor's)  speciality
	 * <p>
	 * The information is a collections of strings structured as {@code ### - SPECIALITY}
	 * where {@code SPECIALITY} is the name of the speciality and 
	 * {@code ###} is the number of patients cured by doctors with such speciality (printed on three characters).
	 * <p>
	 * The elements are sorted first by decreasing count and then by alphabetic speciality.
	 * 
	 * @return the collection of strings with speciality and patient count information.
	 */
	public Collection<String> countPatientsPerSpecialization(){
   		Map<String, Long> countPerSpec = this.pazienti.values()
   				                                         .stream()
   				                                         .filter(p->p.getDoctor()!=null)
   				                                         .collect(Collectors.groupingBy(p->p.getDoctor().getSpecializzazione(), Collectors.counting()));
   		
		return countPerSpec.entrySet()
                   .stream()
                   .sorted(Comparator.comparingLong((Map.Entry<String, Long> e) -> e.getValue()).reversed().thenComparing(e -> e.getKey()))
                   .map(e-> String.format("%3d - %s", e.getValue(), e.getKey()))
                   .collect(Collectors.toList());
	}

}
