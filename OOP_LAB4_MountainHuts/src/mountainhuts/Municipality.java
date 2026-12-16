package mountainhuts;
import java.util.*;

/**
 * Class representing a municipality that hosts a mountain hut.
 * It is a data class with getters for name, province, and altitude
 * 
 */
public class Municipality {
	/* Attribute of the MUNICIPALITY class */
	private String nome;
	private String provincia;
	private Integer altitudine;
	private Map<String, MountainHut> rifugi;
	
	/**
	 * Create a municipality with the given name, province and altitude.
	 * 
	 * @param name municipality's name
	 * @param province municipality's province
	 * @param altitude municipality's altitude
	 */
	public Municipality(String name, String province, Integer altitude) {
		this.nome=name;
		this.provincia=province;
		this.altitudine=altitude;
		this.rifugi=new HashMap<>();
	}

	
	/**
	 * Getter for the municipality's name
	 * 
	 * @return municipality's name
	 */
	public String getName() {
		return nome;
	}

	
	/**
	 * Getter for the municipality's province
	 * 
	 * @return municipality's province
	 */
	public String getProvince() {
		return provincia;
	}

	
	/**
	 * Getter for the municipality's altitude
	 * 
	 * @return municipality's altitude
	 */
	public Integer getAltitude() {
		return altitudine;
	}
	
	
	/**
	 * Add a mountain hut 
	 * 
	 * @param m mountain hut to add
	 */
	public void addRifugio(MountainHut m) {
		if(!this.rifugi.containsKey(m.getName())) {
			this.rifugi.put(m.getName(), m);
		}
	}
	
	
	/**
	 * Getter for the number of mountain huts
	 * 
	 * @return number of mountain huts
	 */
	public int getNumRifugi() {
		return this.rifugi.size();
	}

}
