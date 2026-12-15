package hydraulic;

/**
 * Represents the generic abstract element of an hydraulics system.
 * It is the base class for all elements.
 *
 * Any element can be connect to a downstream element
 * using the method {@link #connect(Element) connect()}.
 */
public abstract class Element {
	/** Attributes of the ELEMENT abstract class. **/
	protected String nome;
	protected Element prec;
	protected Element succ;
	protected double maxFlow;
	
	/**
	 * Constructor
	 * @param name the name of the element
	 */
	public Element(String name){
		this.nome=name;
	}

	
	/**
	 * Getter method
	 * @return the name of the element
	 */
	public String getName(){
		return this.nome;
	}
	
	
	/**
	 * Connects this element to a given element.
	 * The given element will be connected downstream of this element
	 * @param elem the element that will be placed downstream
	 */
	public void connect(Element elem){
		int indexOut=-1;
		
		// Disconnects the current output element, if present
		if(this.succ!=null) {
			this.succ.disconnectInput();
		}
		
		//Disconnects ELEM from the current element to which it is connected at its input
		if(elem!=null && elem.prec!=null) {
			if(elem.prec instanceof Split) {
				indexOut=((Split)elem.prec).getIndexElement(elem);
				((Split)elem.prec).disconnectOutput(indexOut);
			}
			else if(elem.prec instanceof Multisplit) {
				indexOut=((Multisplit)elem.prec).getIndexElement(elem);
				((Multisplit)elem.prec).disconnectOutput(indexOut);
			}
			else {
				elem.prec.disconnectOutput();
			}
		}
		
		// Sets this element as the predecessor of the new output element
		if(elem!=null) {
			elem.prec=this;
		}
		
		// Updates the output connection
		this.succ=elem;
	}
	
	
	/**
	 * Retrieves the element connected downstream of this
	 * @return downstream element
	 */
	public Element getOutput(){
		return this.succ;
	}
	
	
	/**
	 * Defines the maximum input flow acceptable for this element
	 * 
	 * @param maxFlow maximum allowed input flow
	 */
	public void setMaxFlow(double maxFlow) {
		this.maxFlow=maxFlow;
	}
	
	
	/**
	 * Abstract method that requires subclasses to implement
	 * their own system simulation logic.
	 */
	abstract void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck);

	
	/**
	 * Abstract method that requires subclasses to define
	 * how the system is printed.
	 */
	abstract void layout(String padding, StringBuffer print);
	
	
	/**
	 * Retrieves the element connected upstream of this
	 * @return upstream element
	 */
	public Element getInput(){
		return this.prec;
	}
	
	
	/**
	 * Disconnects this element upstream.
	 */
	public void disconnectInput(){
		this.prec=null;
	}
	
	
	/**
	 * Disconnects this element downstream.
	 */
	public void disconnectOutput(){
		if(this.succ!=null) {
			this.succ.disconnectInput();
		}
		this.succ=null;
	}
}
