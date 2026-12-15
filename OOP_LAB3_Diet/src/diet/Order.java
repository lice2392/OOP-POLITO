package diet;

import java.time.LocalTime;
import java.util.*;

/**
 * Represents and order issued by an {@link Customer} for a {@link Restaurant}.
 *
 * When an order is printed to a string is should look like:
 * <pre>
 *  RESTAURANT_NAME, USER_FIRST_NAME USER_LAST_NAME : DELIVERY(HH:MM):
 *  	MENU_NAME_1->MENU_QUANTITY_1
 *  	...
 *  	MENU_NAME_k->MENU_QUANTITY_k
 * </pre>
 */
public class Order implements Comparable<Order>{
	
	/**
	 * Possible order statuses
	 */
	public enum OrderStatus {
		ORDERED, READY, DELIVERED
	}

	
	/**
	 * Accepted payment methods
	 */
	public enum PaymentMethod {
		PAID, CASH, CARD
	}
	
	
	/* Attributes of the ORDER class */
	private Restaurant ristorante;
	private Customer cliente;
	private LocalTime orarioConsegna;
	private OrderStatus statoOrdine;
	private PaymentMethod metodoPagamento;
	private Map<String, Integer> menus;
	
	
	/**
	 * Constructor
	 * 	
	 * @param ristorante the restaurant object where the user made the order
	 * @param cliente the user object making the order
	 * @param orarioConsegna the delivery time
	 */
	public Order(Restaurant ristorante, Customer cliente, LocalTime orarioConsegna) {
		this.ristorante = ristorante;
		this.cliente = cliente;
		this.orarioConsegna = orarioConsegna;
		this.metodoPagamento=PaymentMethod.CASH;
		this.statoOrdine=OrderStatus.ORDERED;
		menus=new TreeMap<>();
	}

	
	/**
	 * Set payment method
	 * @param pm the payment method
	 */
	public void setPaymentMethod(PaymentMethod pm) {
		this.metodoPagamento=pm;
	}

	
	/**
	 * Retrieves current payment method
	 * @return the current method
	 */
	public PaymentMethod getPaymentMethod() {
		return this.metodoPagamento;
	}

	
	/**
	 * Set the new status for the order
	 * @param os new status
	 */
	public void setStatus(OrderStatus os) {
		this.statoOrdine=os;
	}

	
	/**
	 * Retrieves the current status of the order
	 *
	 * @return current status
	 */
	public OrderStatus getStatus() {
		return this.statoOrdine;
	}

	
	/**
	 * Add a new menu to the order with a given quantity
	 *
	 * @param menu	menu to be added
	 * @param quantity quantity
	 * @return the order itself (allows method chaining)
	 */
	public Order addMenus(String menu, int quantity) {
		if(this.menus.containsKey(menu)) {
			this.menus.replace(menu, quantity);
		}
		else {
			this.menus.put(menu, quantity);
		}
		return this;
	}


	/**
	 * Retrieves the restaurant object where the user made the order
	 *
	 * @return restaurant object where the user made the order
	 */
	public Restaurant getRistorante() {
		return ristorante;
	}


	/**
	 * Retrieves the user object who made the order
	 *
	 * @return user object who made the order
	 */
	public Customer getCliente() {
		return cliente;
	}


	/**
	 * Retrieves the delivery time
	 *
	 * @return delivery time
	 */
	public LocalTime getOrarioConsegna() {
		return orarioConsegna;
	}
	
    
    /**
     * When an order is printed to a string, it should be formatted like:
     * "RESTAURANT_NAME, USER_FIRST_NAME USER_LAST_NAME : (DELIVERY_HH:MM):
     *  	MENU_NAME_1->MENU_QUANTITY_1
     *  	...
     *  	MENU_NAME_k->MENU_QUANTITY_k"
     */
	public String toString() {
		StringBuffer ret=new StringBuffer();
		
		ret.append(this.ristorante.getName()).append(", ")
		   .append(this.cliente.toString()).append(" : ")
		   .append("(").append(this.orarioConsegna.toString()).append("):\n");
		
		for(String menu: this.menus.keySet()) {
			ret.append("\t").append(menu).append("->").append(this.menus.get(menu)).append("\n");
		}
		return ret.toString();
	}


	@Override
	public int compareTo(Order o) {
		if(this.ristorante.getName().equals(o.ristorante.getName())) {
			if(this.cliente.getFirstName().equals(o.cliente.getFirstName())) {
				return this.orarioConsegna.compareTo(o.orarioConsegna);
			}
			return this.cliente.getFirstName().compareTo(o.cliente.getFirstName());
		}
		return this.ristorante.getName().compareTo(o.ristorante.getName());
	}
}
