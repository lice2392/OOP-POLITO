package mountainhuts;

import java.util.Optional;

/**
 * Represents a mountain hut
 * 
 * It includes a name, optional altitude, category,
 * number of beds and location municipality.
 *  
 *
 */
public class MountainHut {
	/* Attribute of the MOUNTAINHUT class */
	private String nome;
	private Optional<Integer> altitudine;
	private String categoria;
	private Integer numPostiLetto;
	private Municipality comune;
	
	/**
	 * Create a mountain hut with the given name, altitude (if it is present), category, beds number and municipality
	 * 
	 * @param name mountain hut's name
	 * @param altitude mountain hut's altitude, if it is present
	 * @param category mountain hut's category
	 * @param bedsNumber beds number contained in the mountain hut
	 * @param municipality mountain hut's municipality
	 */
	public MountainHut(String name, Optional<Integer> altitude, String category, Integer bedsNumber, Municipality municipality) {
		this.nome = name;
		this.altitudine = altitude;
		this.categoria = category;
		this.numPostiLetto = bedsNumber;
		this.comune = municipality;
	}

	
	/**
	 * Getter for the mountain hut's name
	 * 
	 * @return mountain hut's name
	 */
	public String getName() {
		return this.nome;
	}

	
	/**
	 * Getter for the mountain hut's altitude, if it is present
	 * 
	 * @return mountain hut's altitude, if it is present
	 */
	public Optional<Integer> getAltitude() {
		return this.altitudine;
	}

	
	/**
	 * Getter for the mountain hut's category
	 * 
	 * @return mountain hut's category
	 */
	public String getCategory() {
		return this.categoria;
	}

	
	/**
	 * Getter for the mountain hut's beds number
	 * 
	 * @return mountain hut's beds number
	 */
	public Integer getBedsNumber() {
		return this.numPostiLetto;
	}

	
	/**
	 * Getter for the mountain hut's municipality
	 * 
	 * @return mountain hut's municipality
	 */
	public Municipality getMunicipality() {
		return this.comune;
	}
}
