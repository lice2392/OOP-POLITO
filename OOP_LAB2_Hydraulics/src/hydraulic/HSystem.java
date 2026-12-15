package hydraulic;

import java.util.Arrays;

/**
 * Main class that act as a container of the elements for
 * the simulation of an hydraulics system 
 * 
 */
public class HSystem {
	/** Attributes of the HSYSTEM class. **/
	private final static int MAX_ELEMENTI = 1000;
	private Element[]elementi = new Element[MAX_ELEMENTI];
	private int nElementi = 0;
	
	/**
	 * Adds a new element to the system
	 * @param elem
	 */
	public void addElement(Element elem){
		if(nElementi<MAX_ELEMENTI) {
			elementi[nElementi++]=elem;
		}
	}
	
	
	/**
	 * returns the element added so far to the system.
	 * If no element is present in the system an empty array (length==0) is returned.
	 * 
	 * @return an array of the elements added to the hydraulic system
	 */
	public Element[] getElements(){
		return Arrays.copyOf(elementi, nElementi);
	}
	
	
	/**
	 * starts the simulation of the system
	 */
	public void simulate(SimulationObserver observer){
		int i;
		Source s=null;
		
		//Searches the source
		for(i=0; i<this.nElementi; i++) {
			if(this.elementi[i] instanceof Source) {
				s=(Source)this.elementi[i];
				break;
			}
		}
		
		s.simulate(observer, SimulationObserver.NO_FLOW, false);
	}
	
	
	/**
	 * Prints the layout of the system starting at each Source
	 */
	public String layout(){
		int i;
		Source s=null;
		StringBuffer system = new StringBuffer("");
		
		//Searches the source
		for(i=0; i<this.nElementi; i++) {
			if(this.elementi[i] instanceof Source) {
				s=(Source)this.elementi[i];
				break;
			}
		}
		
		s.layout("", system);
		return system.toString();
	}
	
	
	
	/**
	 * Deletes a previously added element with the given name from the system
	 */
	public boolean deleteElement(String name) {
		int i, indexEl=-1, indexOut;
		Element del=null, output=null, input;
		Element[]outputs;
		
		//Finds the element to delete and its index
		for(i=0; i<this.nElementi; i++) {
			if(this.elementi[i].getName().equals(name)) {
				del=this.elementi[i];
				indexEl=i;
				break;
			}
		}
		
		//If the element to delete doesn't exit, returns false
		if(del==null) {
			return false;
		}
		
		//If the element to delete is Split or a Multisplit having more than one output connected to other elements, 
		//no operation is performed, and the method returns false.
		if(del instanceof Split && ((Split)del).getNElementiConnessiOutput()>1){
			return false;
		}
		if(del instanceof Multisplit && ((Multisplit)del).getNElementiConnessiOutput()>1){
			return false;
		}
		
		
		//Retrieves the elements connected to the input and the output of the element to delete
		input=del.getInput();
		
		if(del instanceof Split) {
			outputs=((Split)del).getOutputs();
			for(i=0; i<((Split)del).getNOutput(); i++) {
				if(outputs[i]!=null) {
					output=outputs[i];
					break;
				}
			}
		}
		
		else if(del instanceof Multisplit) {
			outputs=((Multisplit)del).getOutputs();
			for(i=0; i<((Multisplit)del).getNOutput(); i++) {
				if(outputs[i]!=null) {
					output=outputs[i];
					break;
				}
			}
		}
		
		else {
			output=del.getOutput();
		}
		
		// Connects the input element to the output element of the element being deleted.
		if(del instanceof Source) {
			if(output!=null) {
				output.disconnectInput();
			}
		}
		
		
		else{
			if(input instanceof Split) {
				if(input!=null) {
					indexOut=((Split)input).getIndexElement(del);
					((Split)input).connect(output, indexOut);
				}
			}
			else if(input instanceof Multisplit) {
				if(input!=null) {
					indexOut=((Multisplit)input).getIndexElement(del);
					((Multisplit)input).connect(output, indexOut);
				}
			}
			else {
				if(input!=null) {
					input.connect(output);
				}
			}
		}
		
		//Removes the element from the array
		for(i=indexEl+1; i<this.nElementi; i++) {
			this.elementi[i-1]=this.elementi[i];
		}
		this.elementi[this.nElementi-1]=null;
		this.nElementi--;
		return true;
	}

	
	/**
	 * starts the simulation of the system; if enableMaxFlowCheck is true,
	 * checks also the elements maximum flows against the input flow
	 */
	public void simulate(SimulationObserver observer, boolean enableMaxFlowCheck) {
		int i;
		Source s=null;
		
		if(enableMaxFlowCheck==false) {
			this.simulate(observer);
		}
		
		else {	
			//Searches the source
			for(i=0; i<this.nElementi; i++) {
				if(this.elementi[i] instanceof Source) {
					s=(Source)this.elementi[i];
					break;
				}
			}
			s.simulate(observer, i, true);
			
		}
	}

}
