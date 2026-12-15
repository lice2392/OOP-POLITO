package hydraulic;

/**
 * Represents a multisplit element, an extension of the Split that allows many outputs
 * 
 * During the simulation each downstream element will
 * receive a stream that is determined by the proportions.
 */

public class Multisplit extends Split {
	/** Attributes of the MULTISPLIT class. **/
	private double proporzioni[];
	
	
	/**
	 * Constructor
	 * @param name name of the Multisplit element
	 * @param numOutput number of outputs
	 */
	public Multisplit(String name, int numOutput) {
		super(name); 
		this.outputs=new Element[numOutput];
		this.numOutput=numOutput;
		this.proporzioni=new double[numOutput];
	}
    
	
	/**
	 * returns the downstream elements
	 * @return array containing the downstream elements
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
		
		if(noutput>=0 && noutput<this.numOutput) {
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
	 * Define the proportion of the output flows w.r.t. the input flow.
	 * 
	 * The sum of the proportions should be 1.0 and 
	 * the number of proportions should be equals to the number of outputs.
	 * Otherwise a check would detect an error.
	 * 
	 * @param proportions the proportions of flow for each output
	 */
	public void setProportions(double... proportions) {
		int i;
		
		for(i=0; i<this.numOutput; i++) {
			this.proporzioni[i]=proportions[i];
		}
	}
	
	
	/**
	 * Defines the simulation behavior of the Multisplit element.
	 * 
	 * @param observer object implementing the SimulationObserver interface
	 * @param inFlow input flow rate
	 * @param enableMaxFlowCheck boolean variable, that, if it is true, is used to check the maximum flow rate
	 */
	public void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck){
		
		//For the multisplit, the input flow is divided into 'numOutput' output flows the proportion according the proportions defined in the array
		// named 'proporzioni'.
		double [] outFlows=new double[numOutput];
		int i;
		
		for(i=0; i<this.numOutput; i++) {
			outFlows[i]=this.proporzioni[i]*inFlow;
		}
		
		observer.notifyFlow("Split", this.nome, inFlow, outFlows);
		
		if(enableMaxFlowCheck==true && inFlow > this.maxFlow) {
			observer.notifyFlowError("Multisplit", this.nome, inFlow, this.maxFlow);
		}
		
		// The input flow rate of the element connected to this element's output
		// is equal to this element's output flow rate.
		for(i=0; i<this.numOutput; i++) {
			this.outputs[i].simulate(observer, outFlows[i], enableMaxFlowCheck);
		}
	}
	
	
	/**
	 * Builds the textual representation of the Multisplit element and its
	 * connected elements, preserving the branching structure of the system.
	 *
	 * @param padding indentation used to align the connected elements
	 * @param print StringBuffer used to build the system representation
	 */
	void layout(String padding, StringBuffer print) {
		int i;
		
		print.append("[").append(this.nome).append("]Multisplit +-> ");
		
		for(i=0; i<numOutput; i++) {
			//ith output
			if(this.outputs[i]==null) {
				print.append("*");
			}
			else {
				this.outputs[i].layout(padding+" ".repeat(17+getName().length()), print);
			}
			
			//Between ith output and (i+i)th output. I can do it only if the output is not the last one
			if(i<numOutput-1) {
				print.append("\n")
		        .append(padding)
		        .append(" ".repeat(13 + getName().length()))
		        .append("|\n")
		        .append(padding)
		        .append(" ".repeat(13 + getName().length()))
		        .append("+-> ");
			}
		}
		
	}
	
	
	/**
	 * Disconnects one of its outputs.
	 * 
	 * @param index the output number to disconnect
	 */
	public void disconnectOutput(int index){
		if(index>=0 && index<this.numOutput) {
			if(this.outputs[index]!=null) {
				this.outputs[index].disconnectInput();
				this.nElementiOutput--;
			}
			this.outputs[index]=null;
		}
	}
}
