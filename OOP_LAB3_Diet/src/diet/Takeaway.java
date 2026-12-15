package diet;

import java.time.LocalTime;
import java.util.*;


/**
 * Represents a takeaway restaurant chain.
 * It allows managing restaurants, customers, and orders.
 */
public class Takeaway {
	/* Attributes of the TAKEAWAY class */
	private Food f;
	private Map<String, Restaurant> ristoranti;
	private Map<String, Customer> clienti;
	private List<Order> ordini;

	/**
	 * Constructor
	 * @param food the reference {@link Food} object with materials and products info.
	 */
	public Takeaway(Food food){
		this.f=food;
		ristoranti=new TreeMap<>();
		clienti=new HashMap<>();
		this.ordini = new ArrayList<>();
	}

	
	/**
	 * Creates a new restaurant with a given name
	 *
	 * @param restaurantName name of the restaurant
	 * @return the new restaurant
	 */
	public Restaurant addRestaurant(String restaurantName) {
		Restaurant r=new Restaurant(restaurantName);
		this.ristoranti.put(restaurantName, r);
		return r;
	}

	
	/**
	 * Retrieves the names of all restaurants
	 *
	 * @return collection of restaurant names
	 */
	public Collection<String> restaurants() {
		List<String> ret=new ArrayList<>();
		
		for(Restaurant r: this.ristoranti.values()) {
			ret.add(r.getName());
		}
		return ret;
	}

	
	/**
	 * Creates a new customer for the takeaway
	 * @param firstName first name of the customer
	 * @param lastName	last name of the customer
	 * @param email		email of the customer
	 * @param phoneNumber mobile phone number
	 *
	 * @return the object representing the newly created customer
	 */
	public Customer registerCustomer(String firstName, String lastName, String email, String phoneNumber) {
		Customer c = new Customer(firstName, lastName, email, phoneNumber);
		this.clienti.put(email, c);
		return c;
	}

	
	/**
	 * Retrieves all registered customers
	 *
	 * @return sorted collection of customers
	 */
	public Collection<Customer> customers(){
		List<Customer> ret=new ArrayList<>();
		
		for(Customer c: this.clienti.values()) {
			ret.add(c);
		}
		ret.sort(Comparator.naturalOrder());
		return ret;
	}


	/**
	 * Creates a new order for the chain.
	 *
	 * @param customer		 customer issuing the order
	 * @param restaurantName name of the restaurant that will take the order
	 * @param time	time of desired delivery
	 * @return order object
	 */
	public Order createOrder(Customer customer, String restaurantName, String time) {
		LocalTime oraConsegna;
		
		if(!this.ristoranti.containsKey(restaurantName) || !this.clienti.containsKey(customer.getEmail()))
			return null;
		
		if(!Time.isOraGiusta(time))
			return null;
		
		Restaurant r = this.ristoranti.get(restaurantName);
		
		oraConsegna=r.getOrarioConsegna(LocalTime.parse(time));
		
		Order o = new Order (r, customer, oraConsegna);
		
		r.addOrder(o);
		customer.addOrder(o);
		this.ordini.add(o);
		return o;
	}

	
	/**
	 * Find all restaurants that are open at a given time.
	 *
	 * @param time the time with format {@code "HH:MM"}
	 * @return the sorted collection of restaurants
	 */
	public Collection<Restaurant> openRestaurants(String time){
		List<Restaurant> ret=new ArrayList<>();
		
		if(!Time.isOraGiusta(time))
			return new ArrayList<>();
		
		for(Restaurant r: this.ristoranti.values()) {
			if(r.isOpenAt(time)) {
				ret.add(r);
			}
		}
		return ret;
	}
}
