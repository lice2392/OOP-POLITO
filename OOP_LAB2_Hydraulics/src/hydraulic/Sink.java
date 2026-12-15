package hydraulic;

/**
 * Represents the sink, i.e. the terminal element of a system
 *
 */
public class Sink extends Element {

	/**
	 * Constructor
	 * @param name
	 */
	public Sink(String name) {
		super(name);
	}
	
	
	@Override
	public void connect(Element elem){
	}
	
	
	/**
	 * Defines the simulation behavior of the Sink element.
	 * 
	 * @param observer object implementing the SimulationObserver interface
	 * @param inFlow input flow rate
	 * @param enableMaxFlowCheck boolean variable, that, if it is true, is used to check the maximum flow rate
	 */
	public void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck){
		
		observer.notifyFlow("Sink", this.nome, inFlow, SimulationObserver.NO_FLOW);
		
		if(enableMaxFlowCheck==true && inFlow > this.maxFlow) {
			observer.notifyFlowError("Sink", this.nome, inFlow, this.maxFlow);
		}
	}
	
	
	/**
	 * Builds the textual representation of the Sink element and its
	 * connected elements, preserving the branching structure of the system.
	 *
	 * @param padding indentation used to align the connected elements
	 * @param print StringBuffer used to build the system representation
	 * 
	 */
	void layout(String padding, StringBuffer print) {
		print.append("[").append(this.nome).append("]Sink");
	}
	
}
