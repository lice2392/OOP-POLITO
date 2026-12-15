package diet;

import java.util.ArrayList;
import java.util.List;

public class Customer implements Comparable<Customer>{
	/* Attributes of the CUSTOMER class */
	private String nome;
	private String cognome;
	private String email;
	private String telefono;
	private List<Order> ordini;
	
	
	/**
	 * Constructor
	 * 
	 * @param nome customer's name
	 * @param cognome customer's surname
	 * @param email customer's email address
	 * @param telefono customer's phone number
	 */
	
	public Customer(String nome, String cognome, String email, String telefono) {
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
		this.telefono = telefono;
		this.ordini=new ArrayList<>();
	}

	
	/**
	 * Getter for the customer's name
	 * 
	 * @return customer's name
	 */
	public String getFirstName() {
		return nome;
	}
	
	
	/**
	 * Getter for the customer's surname
	 * 
	 * @return customer's surname
	 */
	public String getLastName() {
		return cognome;
	}
	
	
	/**
	 * Getter for the customer's email address
	 * 
	 * @return customer's email address
	 */
	public String getEmail() {
		return email;
	}
	
	
	/**
	 * Getter for the customer's phone number
	 * 
	 * @return customer's phone number
	 */
	public String getPhone() {
		return telefono;
	}
	
	
	/**
	 * Setter for the customer's email address
	 * 
	 * @param email the email address to set
	 */
	public void SetEmail(String email) {
		this.email=email;
	}

	
	/**
	 * Setter for the customer's phone number
	 * 
	 * @param phone the phone number to set
	 */
	public void setPhone(String phone) {
		this.telefono=phone;
	}


	/**
	 * The string representation of a User object returns the first name separated by a space and followed by the last name.
	 */
	@Override
	public String toString() {
		return nome + " " + cognome;
	}


	@Override
	public int compareTo(Customer o) {
		if(this.cognome.equals(o.cognome)) {
			return this.nome.compareTo(o.nome);
		}
		return this.cognome.compareTo(o.cognome);
	}
	
	
	/**
	 * Adds an order to the list of orders made by the customer.
	 *
	 * @param o the order to add
	 */
	public void addOrder(Order o) {
		this.ordini.add(o);
	}
}
