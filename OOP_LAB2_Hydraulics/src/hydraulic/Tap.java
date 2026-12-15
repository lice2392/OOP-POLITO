package hydraulic;

/**
 * Represents a tap that can interrupt the flow.
 * 
 * The status of the tap is defined by the method
 * {@link #setOpen(boolean) setOpen()}.
 */

public class Tap extends Element {
	/** Attributes of the TAP class. **/
	private boolean isOpen;

	public Tap(String name) {
		super(name);
	}
	
	
	/**
	 * Defines whether the tap is open or closed.
	 * 
	 * @param open  opening level
	 */
	public void setOpen(boolean open){
		this.isOpen=open;
	}
	
	
	/**
	 * Defines the simulation behavior of the Tap element.
	 * 
	 * @param observer object implementing the SimulationObserver interface
	 * @param inFlow input flow rate
	 * @param enableMaxFlowCheck boolean variable, that, if it is true, is used to check the maximum flow rate
	 */
	public void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck){
		double outFlow;
		
		//If the tap is open, the output flow rate is equal to the input flow rate; otherwise, the output flow rate is zero.
		if(this.isOpen==true) {
			outFlow=inFlow;
		}
		else {
			outFlow=0;
		}
		
		observer.notifyFlow("Tap", this.nome, inFlow, outFlow);
		
		if(enableMaxFlowCheck==true && inFlow > this.maxFlow) {
			observer.notifyFlowError("Tap", this.nome, inFlow, this.maxFlow);
		}
		
		// The input flow rate of the element connected to this element's output
		// is equal to this element's output flow rate.
		this.succ.simulate(observer, outFlow, enableMaxFlowCheck);
	}
	
	
	/**
	 * Builds the textual representation of the Tap element and its
	 * connected elements, preserving the branching structure of the system.
	 *
	 * @param padding indentation used to align the connected elements
	 * @param print StringBuffer used to build the system representation
	 */
	void layout(String padding, StringBuffer print) {
		print.append("[").append(this.nome).append("]Tap -> ");
		
		if(this.succ==null) {
			print.append("*");
		}
		
		else {
			padding+=" ".repeat(9+this.nome.length());
			this.succ.layout(padding, print);
		}
	}

}
