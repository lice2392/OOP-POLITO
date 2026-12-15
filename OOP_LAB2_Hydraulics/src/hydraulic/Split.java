package hydraulic;

/**
 * Represents a split element, a.k.a. T element
 * 
 * During the simulation each downstream element will
 * receive a stream that is half the input stream of the split.
 */

public class Split extends Element {
	/** Attributes of the SPLIT class. **/
	protected Element[]outputs;
	protected int nElementiOutput;
	protected int numOutput;
	

	/**
	 * Constructor
	 * @param name name of the Split element
	 */
	public Split(String name) {
		super(name);
		this.numOutput=2;
		this.outputs=new Element[2];
		this.nElementiOutput=0;
	}
    
	
	/**
	 * returns the downstream elements
	 * @return array containing the two downstream elements
	 */
    public Element[] getOutputs(){
        return this.outputs;
    }

    
    /**
     * connect one of the outputs of this split to a
     * downstream component.
     * 
     * @param elem  the element to be connected downstream
     * @param noutput the output number to be used to connect the element
     */
	public void connect(Element elem, int noutput){
		int indexOut=-1;
		
		if(noutput==0 || noutput==1) {
			// Disconnects the current output element, if present
			if(this.outputs[noutput] != null) {
			    this.outputs[noutput].disconnectInput();

			    // Decreases the number of connected output elements if the output is removed
			    if(elem == null) {
			        this.nElementiOutput--;
			    }
			}
			// Increases the number of connected output elements if a new connection is established
			else if(this.outputs[noutput] == null && elem != null) {
			    this.nElementiOutput++;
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
			if(elem != null) {
			    elem.prec = this;
			}

			// Updates the output connection
			this.outputs[noutput] = elem;	
		}
	}
	
	
	/**
	 * Defines the simulation behavior of the Split element.
	 * 
	 * @param observer object implementing the SimulationObserver interface
	 * @param inFlow input flow rate
	 * @param enableMaxFlowCheck boolean variable, that, if it is true, is used to check the maximum flow rate
	 */
	public void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck){
		
		//For the T split the input flow is divided into two equal output flows
		double outFlow=inFlow/2;
		
		observer.notifyFlow("Split", this.nome, inFlow, outFlow, outFlow);
		
		if(enableMaxFlowCheck==true && inFlow > this.maxFlow) {
			observer.notifyFlowError("Split", this.nome, inFlow, this.maxFlow);
		}
		
		// The input flow rate of the element connected to this element's output
		// is equal to this element's output flow rate.
		this.outputs[0].simulate(observer, outFlow, enableMaxFlowCheck);
		this.outputs[1].simulate(observer, outFlow, enableMaxFlowCheck);
	}


	/**
	 * Builds the textual representation of the Split element and its
	 * connected elements, preserving the branching structure of the system.
	 *
	 * @param padding indentation used to align the connected elements
	 * @param print StringBuffer used to build the system representation
	 */
	void layout(String padding, StringBuffer print) {
		print.append("[").append(this.nome).append("]Split +-> ");
		
		
		//1st OUTPUT
		if(this.outputs[0]==null) {
			print.append("*");
		}
		else {
			this.outputs[0].layout(padding+" ".repeat(12+getName().length()), print);
		}
		
		//Between first and second output
		print.append("\n")
        .append(padding)
        .append(" ".repeat(8 + getName().length()))
        .append("|\n")
        .append(padding)
        .append(" ".repeat(8 + getName().length()))
        .append("+-> ");

		
		//2nd OUTPUT
		if(this.outputs[1]==null) {
			print.append("*");
		}
		else {
			this.outputs[1].layout(padding+" ".repeat(12+getName().length()), print);
		}
		
	}


	/**
	 * Getter for the number of elements connected to its outputs.
	 * 
	 * @return number of elements connected to its outputs.
	 */
	public int getNElementiConnessiOutput() {
		return nElementiOutput;
	}
	
	
	/**
	 * Getter for the number of outputs.
	 * 
	 * @return number of outputs.
	 */
	public int getNOutput() {
		return this.numOutput;
	}
	
	
	/**
	 * 
	 * @param elem element connected to one of its outputs
	 * @return the index of the output which the element is connected to, -1 otherwise
	 */
	public int getIndexElement(Element elem) {
		int i;
		
		for(i=0; i<this.numOutput; i++) {
			if(elem==this.outputs[i])
				return i;
		}
		return -1;
	}
	
	
	/**
	 * Disconnects one of its outputs.
	 * 
	 * @param index the output number to disconnect
	 */
	public void disconnectOutput(int index){
		if(index==0 || index==1) {
			if(this.outputs[index]!=null) {
				this.outputs[index].disconnectInput();
				this.nElementiOutput--;
			}
			this.outputs[index]=null;
		}
	}
	
}
