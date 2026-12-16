package mountainhuts;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

/**
 * Class {@code Region} represents the main facade
 * class for the mountains hut system.
 * 
 * It allows defining and retrieving information about
 * municipalities and mountain huts.
 *
 */
public class Region {
	/* Attributes of the REGION class */
	private String nome;
	private List<RangeAltitudine> altitudini;
	private Map<String, Municipality> comuni;
	private Map<String, MountainHut> rifugi;

	/**
	 * Create a region with the given name.
	 * 
	 * @param name the name of the region
	 */
	public Region(String name) {
		this.nome=name;
		this.altitudini=new ArrayList<>();
		this.comuni=new HashMap<>();
		this.rifugi=new HashMap<>();
	}

	
	/**
	 * Return the name of the region.
	 * 
	 * @return the name of the region
	 */
	public String getName() {
		return this.nome;
	}

	
	/**
	 * Create the ranges given their textual representation in the format
	 * "[minValue]-[maxValue]".
	 * 
	 * @param ranges an array of textual ranges
	 *            
	 */
	public void setAltitudeRanges(String... ranges) {
		List<RangeAltitudine> vet = new ArrayList<>();
		String[] parti;
		int min, max;
		RangeAltitudine r;
		
		//Process the array containing the ranges
		for(String range: ranges) {
			//Check that the string follows the format "[minValue]-[maxValue]"
			parti=range.split("-");
			//Check that the range contains the '-' separator
			if(parti.length!=2)
				return;
			//Check that both strings contain only digits
			try {
				min=Integer.parseInt(parti[0]);
				max=Integer.parseInt(parti[1]);
				//Check that the minimum value is less than or equal to the maximum value
				if(min>=max)
					return;
				r=new RangeAltitudine(min, max);
				vet.add(r);
			}catch(NumberFormatException e) {
				return;
			}
		}
		
		if(!this.altitudini.isEmpty()) {
			this.altitudini.clear();
		}
		this.altitudini.addAll(vet);
	}

	
	/**
	 * Return the textual representation in the format "[minValue]-[maxValue]" of
	 * the range including the given altitude or return the default range "0-INF".
	 * 
	 * @param altitude the geographical altitude
	 * @return a string representing the range
	 */
	public String getAltitudeRange(Integer altitude) {
		// Iterate through the defined ranges
		for(RangeAltitudine range: this.altitudini) {
			// If the given altitude belongs to the current range (upper bound inclusive), return the string representing the range
			if(altitude.compareTo(range.getMin())>0 && altitude.compareTo(range.getMax())<=0) {
				return range.toString();
			}
		}
		
		// If the altitude does not belong to any of the defined ranges, return this string
		return "0-INF";
	}

	
	/**
	 * Return all the municipalities available.
	 * 
	 * The returned collection is unmodifiable
	 * 
	 * @return a collection of municipalities
	 */
	public Collection<Municipality> getMunicipalities() {
		return this.comuni.values();
	}

	
	/**
	 * Return all the mountain huts available.
	 * 
	 * The returned collection is unmodifiable
	 * 
	 * @return a collection of mountain huts
	 */
	public Collection<MountainHut> getMountainHuts() {
		return this.rifugi.values();
	}

	
	/**
	 * Create a new municipality if it is not already available or find it.
	 * Duplicates must be detected by comparing the municipality names.
	 * 
	 * @param name the municipality name
	 * @param province the municipality province
	 * @param altitude the municipality altitude
	 * @return the municipality
	 */
	public Municipality createOrGetMunicipality(String name, String province, Integer altitude) {
		if(this.comuni.containsKey(name)) {
			return this.comuni.get(name);
		}
		Municipality m = new Municipality(name, province, altitude);
		this.comuni.put(name, m);
		return m;
	}

	
	/**
	 * Create a new mountain hut if it is not already available or find it.
	 * Duplicates must be detected by comparing the mountain hut names.
	 *
	 * @param name the mountain hut name
	 * @param category the mountain hut category
	 * @param bedsNumber the number of beds in the mountain hut
	 * @param municipality the municipality in which the mountain hut is located
	 * @return the mountain hut
	 */
	public MountainHut createOrGetMountainHut(String name, String category, Integer bedsNumber, Municipality municipality) {
		if(this.rifugi.containsKey(name)) {
			return this.rifugi.get(name);
		}
		MountainHut m = new MountainHut(name, Optional.ofNullable(null), category, bedsNumber, municipality);
		this.rifugi.put(name, m);
		municipality.addRifugio(m);
		return m;
	}

	
	/**
	 * Create a new mountain hut if it is not already available or find it.
	 * Duplicates must be detected by comparing the mountain hut names.
	 * 
	 * @param name the mountain hut name
	 * @param altitude the mountain hut altitude
	 * @param category the mountain hut category
	 * @param bedsNumber the number of beds in the mountain hut
	 * @param municipality the municipality in which the mountain hut is located
	 * @return a mountain hut
	 */
	public MountainHut createOrGetMountainHut(String name, Integer altitude, String category, Integer bedsNumber, Municipality municipality) {
		if(this.rifugi.containsKey(name)) {
			return this.rifugi.get(name);
		}
		MountainHut m = new MountainHut(name, Optional.ofNullable(altitude), category, bedsNumber, municipality);
		this.rifugi.put(name, m);
		municipality.addRifugio(m);
		return m;
	}

	
	/**
	 * Creates a new region and loads its data from a file.
	 * 
	 * The file must be a CSV file and it must contain the following fields:
	 * <ul>
	 * <li>{@code "Province"},
	 * <li>{@code "Municipality"},
	 * <li>{@code "MunicipalityAltitude"},
	 * <li>{@code "Name"},
	 * <li>{@code "Altitude"},
	 * <li>{@code "Category"},
	 * <li>{@code "BedsNumber"}
	 * </ul>
	 * 
	 * The fields are separated by a semicolon (';'). The field {@code "Altitude"}
	 * may be empty.
	 * 
	 * @param name the name of the region
	 * @param file the path of the file
	 */
	public static Region fromFile(String name, String file) {

	    List<String> righeFile;
	    Region r;
	    Municipality mu;
	    String provincia, nomeComune, altitudineC, nomeRifugio, altitudineR, categoriaR, numPostiLetto;
	    String[] parti;
	    Integer altC, altR=-1, bedN;

	    // Read the file and create a new region
	    righeFile=Region.readData(file);
	    r=new Region(name);

	    // Process each line of the file
	    for(String riga: righeFile) {

	        // Split the line into fields using the semicolon as separator
	        parti=riga.split(";");

	        // Skip the line if it does not contain exactly seven fields
	        if(parti.length!=7){
	            continue;
	        }

	        // Assign each field to its corresponding variable
	        provincia=parti[0];
	        nomeComune=parti[1];
	        altitudineC=parti[2];
	        nomeRifugio=parti[3];
	        altitudineR=parti[4];
	        categoriaR=parti[5];
	        numPostiLetto=parti[6];

	        // Convert the numeric fields into integers
	        try {
	            altC=Integer.parseInt(altitudineC);

	            // Convert the refuge altitude only if the corresponding field is not empty
	            if(!altitudineR.equals("")) {
	                altR=Integer.parseInt(altitudineR);
	            }

	            bedN=Integer.parseInt(numPostiLetto);

	        } catch(NumberFormatException e) {

	            // Skip the line if one of the numeric fields contains an invalid value
	            continue;
	        }

	        // Retrieve the municipality or create it if it does not exist
	        mu=r.createOrGetMunicipality(nomeComune, provincia, altC);

	        // Create the mountain hut with its altitude if the corresponding field is not empty
	        if(!altitudineR.equals("")) {
	            r.createOrGetMountainHut(nomeRifugio, altR, categoriaR, bedN, mu);
	        }

	        // Otherwise, create the mountain hut without specifying its altitude
	        else {
	            r.createOrGetMountainHut(nomeRifugio, categoriaR, bedN, mu);
	        }
	    }

	    // Return the region containing the data read from the file
	    return r;
	}

	
	/**
	 * Reads the lines of a text file.
	 *
	 * @param file path of the file
	 * @return a list with one element per line
	 */
	public static List<String> readData(String file) {
		try (BufferedReader in = new BufferedReader(new FileReader(file))) {
			return in.lines().collect(toList());
		} catch (IOException e) {
			System.err.println(e.getMessage());
			return new ArrayList<>();
		}
	}

	
	/**
	 * Count the number of municipalities with at least a mountain hut per each
	 * province.
	 * 
	 * @return a map with the province as key and the number of municipalities as
	 *         value
	 */
	public Map<String, Long> countMunicipalitiesPerProvince() {
		return this.comuni.values().stream().collect(Collectors.groupingBy(c -> c.getProvince(), Collectors.counting()));
	}

	
	/**
	 * Count the number of mountain huts per each municipality within each province.
	 * 
	 * @return a map with the province as key and, as value, a map with the
	 *         municipality as key and the number of mountain huts as value
	 */
	public Map<String, Map<String, Long>> countMountainHutsPerMunicipalityPerProvince() {
		return this.comuni.values()
						   .stream()
						   .collect(Collectors.groupingBy(
								      c->c.getProvince(), 
								      Collectors.toMap(c->c.getName(), c->(long)c.getNumRifugi()))
								    );
	}

	
	/**
	 * Count the number of mountain huts per altitude range. If the altitude of the
	 * mountain hut is not available, use the altitude of its municipality.
	 * 
	 * @return a map with the altitude range as key and the number of mountain huts
	 *         as value
	 */
	public Map<String, Long> countMountainHutsPerAltitudeRange() {
		return this.rifugi.values()
				           .stream()
						   .collect(Collectors.groupingBy(
									   r->r.getAltitude().isPresent()? this.getAltitudeRange(r.getAltitude().get())
											                         : this.getAltitudeRange(r.getMunicipality().getAltitude()), 
									   Collectors.counting()));
	}

	
	/**
	 * Compute the total number of beds available in the mountain huts per each
	 * province.
	 * 
	 * @return a map with the province as key and the total number of beds as value
	 */
	public Map<String, Integer> totalBedsNumberPerProvince() {
		return this.rifugi.values()
						  .stream()
						  .collect(Collectors.groupingBy(r->r.getMunicipality().getProvince(), Collectors.summingInt(r->r.getBedsNumber())));
	}

	
	/**
	 * Compute the maximum number of beds available in a single mountain hut per
	 * altitude range. If the altitude of the mountain hut is not available, use the
	 * altitude of its municipality.
	 * 
	 * @return a map with the altitude range as key and the maximum number of beds
	 *         as value
	 */
	public Map<String, Optional<Integer>> maximumBedsNumberPerAltitudeRange() {
		return this.rifugi.values()
				          .stream()
						  .collect(Collectors.groupingBy(
								      r->r.getAltitude().isPresent()? this.getAltitudeRange(r.getAltitude().get())
								    		                        : this.getAltitudeRange(r.getMunicipality().getAltitude()), 
								      Collectors.mapping(r->r.getBedsNumber(), Collectors.maxBy(Integer::compareTo))));
	}

	
	/**
	 * Compute the municipality names per number of mountain huts in a municipality.
	 * The lists of municipality names must be in alphabetical order.
	 * 
	 * @return a map with the number of mountain huts in a municipality as key and a
	 *         list of municipality names as value
	 */
	public Map<Long, List<String>> municipalityNamesPerCountOfMountainHuts() {
		return this.comuni.values()
						   .stream()
						   .collect(Collectors.groupingBy(c->(long)c.getNumRifugi(), Collectors.mapping(c->c.getName(), Collectors.collectingAndThen(Collectors.toList(), lista -> lista.stream().sorted().toList()))));
	}
}
