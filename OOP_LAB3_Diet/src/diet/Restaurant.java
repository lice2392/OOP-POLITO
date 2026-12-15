package diet;

import java.time.LocalTime;
import java.util.*;
import diet.Order.OrderStatus;

/**
 * Represents a restaurant class with given opening times and a set of menus.
 */
public class Restaurant {
	/* Attributes of the RESTAURANT class */
	private String nome;
	private List<LocalTime> orari;
	private Map<String, Menu> menus;
	private List<Order> ordini;
	
	/**
	 * Constructor
	 * 
	 * @param nome Restaurant's name
	 */
	public Restaurant(String nome) {
		this.nome = nome;
		this.orari=new ArrayList<>();
		this.menus=new HashMap<>();
		this.ordini=new ArrayList<>();
	}

	
	/**
	 * retrieves the name of the restaurant.
	 *
	 * @return name of the restaurant
	 */
	public String getName() {
		return nome;
	}

	
	/**
	 * Define opening times.
	 * Accepts an array of strings (even number of elements) in the format {@code "HH:MM"},
	 * so that the closing hours follow the opening hours
	 * (e.g., for a restaurant opened from 8:15 until 14:00 and from 19:00 until 00:00,
	 * arguments would be {@code "08:15", "14:00", "19:00", "00:00"}).
	 *
	 * @param hm sequence of opening and closing times
	 */
	public void setHours(String ... hm) {
	    LocalTime apertura, chiusura, chiusuraPrec=null, firstOp, lastCl;
	    String orarioA, orarioC;
	    List<LocalTime> nuoviOrari = new ArrayList<>();   
	    int i;

	    // Check that the number of arguments is even and not equal to zero
	    if (hm.length % 2 != 0 || hm.length == 0)
	        return;

	    // Process opening and closing times in pairs
	    for (i = 0; i < hm.length; i += 2) {
	        orarioA = hm[i];
	        orarioC = hm[i + 1];

	        //Check if the opening time and the closing time are valid strings
	        if(!Time.isOraGiusta(orarioA) || !Time.isOraGiusta(orarioC))
	        	return;

	        //Create LocalDateTime variables
	        apertura=LocalTime.parse(orarioA);
	        chiusura=LocalTime.parse(orarioC);

	        //Check that the actual opening time comes after the previous closing time
	        if(i>0) {
	        	if(Time.isOrarioAM(apertura) && Time.isOrarioAM(chiusuraPrec) && !apertura.isAfter(chiusuraPrec))
	        		return;
	        	
	        	if(Time.isOrarioPM(apertura) && Time.isOrarioPM(chiusuraPrec) && !apertura.isAfter(chiusuraPrec))
	        		return;
	        }
	        
	        // Check that closing time comes after opening time
	        if(Time.isOrarioAM(apertura) && Time.isOrarioAM(chiusura) && !apertura.isBefore(chiusura))
	        	return;
	        
	        if(Time.isOrarioPM(apertura) && Time.isOrarioPM(chiusura) && !apertura.isBefore(chiusura))
	        	return;

	        // Store times in the standard HH:MM format
	        nuoviOrari.add(apertura);
	        nuoviOrari.add(chiusura);
	        
	        //In the new iteration, I keep track of the closing time of the previous one
	        chiusuraPrec=chiusura;
	    }
	    
	    //Check that the first opening time comes before the last closing time
	    firstOp=nuoviOrari.get(0);
	    lastCl=nuoviOrari.get(nuoviOrari.size()-1);
	    
	    if(Time.isOrarioAM(firstOp) && Time.isOrarioAM(lastCl) && !firstOp.isAfter(lastCl))
	    	return;
	    
	    if(Time.isOrarioPM(firstOp) && Time.isOrarioPM(lastCl) && !firstOp.isBefore(lastCl))
	    	return;
	    

	    // Replace previous opening times only if all new times are valid
	    this.orari.clear();
	    this.orari.addAll(nuoviOrari);
	}
	

	/**
	 * Checks whether the restaurant is open at the given time.
	 *
	 * @param time time to check
	 * @return {@code true} is the restaurant is open at that time
	 */
	public boolean isOpenAt(String time){
		LocalTime orario, orarioA, orarioC;
		int i;
		
		if(!Time.isOraGiusta(time))
			return false;
		
		orario=LocalTime.parse(time);
		
		for(i=0; i<this.orari.size(); i+=2) {
			orarioA=this.orari.get(i);
			orarioC=this.orari.get(i+1);
			
			if(Time.isOrarioPM(orarioA) && Time.isOrarioAM(orarioC)) {
				if(!orario.isBefore(orarioA) || orario.isBefore(orarioC))
					return true;
			}
			else {
				if(!orario.isBefore(orarioA) && orario.isBefore(orarioC))
					return true;
			}
		}
		return false;
	}

	
	/**
	 * Adds a menu to the list of menus offered by the restaurant
	 *
	 * @param menu	the menu
	 */
	public void addMenu(Menu menu) {
		this.menus.put(menu.getName(), menu);
	}

	
	/**
	 * Gets the restaurant menu with the given name
	 *
	 * @param name	name of the required menu
	 * @return menu with the given name
	 */
	public Menu getMenu(String name) {
		return this.menus.get(name);
	}

	
	/**
	 * Retrieve all order with a given status with all the relative details in text format.
	 *
	 * @param status the status to be matched
	 * @return textual representation of orders
	 */
	public String ordersWithStatus(OrderStatus status) {
		StringBuffer s=new StringBuffer();
		
		this.ordini.sort(Comparator.naturalOrder());
		
		for(Order o: this.ordini) {
			if(o.getStatus().equals(status)) {
				s.append(o.toString());
			}
		}
		return s.toString();
	}
	
	
	/**
	 * Adds an order to the list of orders placed at the restaurant.
	 *
	 * @param o the order to add
	 */
	public void addOrder(Order o) {
		this.ordini.add(o);
	}
	
	
	/**
	 * Determines the delivery time based on the restaurant's opening hours.
	 * If the requested time falls within the restaurant's opening hours,
	 * it is returned unchanged. Otherwise, the first subsequent opening time
	 * is returned.
	 *
	 * @param orario the requested delivery time
	 * @return the requested time if the restaurant is open, or the next opening time
	 */
	public LocalTime getOrarioConsegna(LocalTime orario) {
		int i;
		LocalTime orarioA;
		
		
		//If the restaurant is open at ORARIO, returns it as delivery time
		if(this.isOpenAt(orario.toString()))
			return orario;
		
		// Search for the first opening time later than the requested time
		for(i=0; i<this.orari.size(); i+=2) {
			orarioA=this.orari.get(i);
			
			if(orario.isBefore(orarioA))
				return orarioA;
		}
		
		// The requested time is later than the last closing time.
	    // Return the first opening time of the next day.
		return this.orari.get(0);
	}

}
