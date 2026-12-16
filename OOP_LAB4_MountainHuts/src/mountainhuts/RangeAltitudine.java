package mountainhuts;

/**
 * The private class {@link RangeAltitudine} represents a range of altitude
 */
public class RangeAltitudine{
	/* Attribute of the RANGEALTITUDINE class */
	private Integer min;
	private Integer max;
	
	/**
	 * Create a range of altitude with the given minimum and maximum values.
	 * 
	 * @param min minimum value
	 * @param max maximum value
	 */
	public RangeAltitudine(Integer min, Integer max) {
		this.min = min;
		this.max = max;
	}

	
	/**
	 * Getter for the minimum value of the range
	 * 
	 * @return minimum value of the range
	 */
	public Integer getMin() {
		return min;
	}


	/**
	 * Getter for the maximum value of the range
	 * 
	 * @return maximum value of the range
	 */
	public Integer getMax() {
		return max;
	}
	
	
	/**
	 * The string describing the range has the format "[minValue]-[maxValue]"
	 */
	public String toString() {
		return this.min + "-" + this.max;
	}
	
}
