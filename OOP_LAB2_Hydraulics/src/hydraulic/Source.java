package hydraulic;

/**
 * Represents a source of water, i.e. the initial element for the simulation.
 *
 * The status of the source is defined through the method
 * {@link #setFlow(double) setFlow()}.
 */
public class Source extends Element {
	/** Attributes of the SOURCE class. **/
	private double flow;

	public Source(String name) {
		super(name);
	}

	
	/**
	 * defines the flow produced by the source
	 * 
	 * @param flow
	 */
	public void setFlow(double flow){
		this.flow=flow;
	}
	
	
	/**
	 * Defines the simulation behavior of the Source element.
	 * 
	 * @param observer object implementing the SimulationObserver interface
	 * @param inFlow input flow rate
	 * @param enableMaxFlowCheck boolean variable, that, if it is true, is used to check the maximum flow rate
	 */
	public void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck){
		
		//The output flow rate is equal to the flow produced by the source
		double outFlow=this.flow;
		
		observer.notifyFlow("Source", this.nome, inFlow, outFlow);
		
		// The input flow rate of the element connected to this element's output
		// is equal to this element's output flow rate.
		this.succ.simulate(observer, outFlow, enableMaxFlowCheck);
	}


	/**
	 * Builds the textual representation of the Source element and its
	 * connected elements, preserving the branching structure of the system.
	 *
	 * @param padding indentation used to align the connected elements
	 * @param print StringBuffer used to build the system representation
	 */
	void layout(String padding, StringBuffer print) {
		print.append("[").append(this.nome).append("]Source -> ");
		
		if(this.succ==null) {
			print.append("*");
		}
		
		else {
			this.succ.layout(padding+" ".repeat(12+this.nome.length()), print);
		}
	}
	
}
