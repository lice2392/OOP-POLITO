package diet;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents a recipe of the diet.
 * 
 * A recipe consists of a a set of ingredients that are given amounts of raw materials.
 * The overall nutritional values of a recipe can be computed
 * on the basis of the ingredients' values and are expressed per 100g
 * 
 *
 */
public class Recipe implements NutritionalElement {
	/* Attributes of the RECIPE class */
	private String nome;
	private Food f;
	private Map<String, Double> ingredienti;
	
	/**
	 * Constructor
	 * @param nome recipe's name
	 * @param f Food class containing the raw materials that compose it
	 */
	public Recipe(String nome, Food f) {
		this.nome = nome;
		this.f = f;
		this.ingredienti=new LinkedHashMap<>();
	}

	
	/**
	 * Adds the given quantity of an ingredient to the recipe.
	 * The ingredient is a raw material.
	 * 
	 * @param material the name of the raw material to be used as ingredient
	 * @param quantity the amount in grams of the raw material to be used
	 * @return the same Recipe object, it allows method chaining.
	 */
	public Recipe addIngredient(String material, double quantity) {
		
		if(!this.ingredienti.containsKey(material)) {
			this.ingredienti.put(material, quantity);
		}
		else {
			this.ingredienti.replace(material, quantity);
		}
		return this;
	}

	
	@Override
	public String getName() {
		return nome;
	}

	
	@Override
	public double getCalories() {
		MateriaPrima materia;
		double quantitaRaw, totCaloriesEff=0, calMat, totQuantita=0;
		
		if (this.ingredienti.isEmpty()) return 0;
		
		for(String nomeMateria: this.ingredienti.keySet()) {
			materia = (MateriaPrima)f.getRawMaterial(nomeMateria);
			quantitaRaw=this.ingredienti.get(nomeMateria);
			
			// Calories are expressed per 100 g of raw material.
			calMat=materia.getCalories();
			
			//Calculates the real calories for the recipe
			totCaloriesEff+=((quantitaRaw*calMat)/100.0);
			
			//Calculates the total quantity of raw materials
			totQuantita+=quantitaRaw;	
		}
		
		// Calories are expressed per 100 g of recipe.
		return (totCaloriesEff*100)/totQuantita;
	}
	

	@Override
	public double getProteins() {
		MateriaPrima materia;
		double quantitaRaw, totProteinsEff=0, proMat, totQuantita=0;
		
		if (this.ingredienti.isEmpty()) return 0;
		
		for(String nomeMateria: this.ingredienti.keySet()) {
			materia = (MateriaPrima)f.getRawMaterial(nomeMateria);
			quantitaRaw=this.ingredienti.get(nomeMateria);
			
			// Proteins are expressed per 100 g of raw material.
			proMat=materia.getProteins();
			
			//Calculates the real proteins for the recipe
			totProteinsEff+=((quantitaRaw*proMat)/100.0);
			
			//Calculates the total quantity of raw materials
			totQuantita+=quantitaRaw;	
		}
		
		// Proteins are expressed per 100 g of recipe.
		return (totProteinsEff*100)/totQuantita;
	}

	
	@Override
	public double getCarbs() {
		MateriaPrima materia;
		double quantitaRaw, totCarbsEff=0, carbMat, totQuantita=0;
		
		if (this.ingredienti.isEmpty()) return 0;
		
		for(String nomeMateria: this.ingredienti.keySet()) {
			materia = (MateriaPrima)f.getRawMaterial(nomeMateria);
			quantitaRaw=this.ingredienti.get(nomeMateria);
			
			// Carbs are expressed per 100 g of raw material.
			carbMat=materia.getCarbs();
			
			//Calculates the real carbs for the recipe
			totCarbsEff+=((quantitaRaw*carbMat)/100.0);
			
			//Calculates the total quantity of raw materials
			totQuantita+=quantitaRaw;	
		}
		
		// Carbs are expressed per 100 g of recipe.
		return (totCarbsEff*100)/totQuantita;
	}
	
	
	@Override
	public double getFat() {
		MateriaPrima materia;
		double quantitaRaw, totFatsEff=0, fatMat, totQuantita=0;
		
		if (this.ingredienti.isEmpty()) return 0;
		
		for(String nomeMateria: this.ingredienti.keySet()) {
			materia = (MateriaPrima)f.getRawMaterial(nomeMateria);
			quantitaRaw=this.ingredienti.get(nomeMateria);
			
			// Fats are expressed per 100 g of raw material.
			fatMat=materia.getFat();
			
			//Calculates the real fats for the recipe
			totFatsEff+=((quantitaRaw*fatMat)/100.0);
			
			//Calculates the total quantity of raw materials
			totQuantita+=quantitaRaw;	
		}
		
		// Fat are expressed per 100 g of recipe.
		return (totFatsEff*100)/totQuantita;
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Recipe} class it must always return {@code true}:
	 * a recipe expresses nutritional values per 100g
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return true;
	}


	/**
	 * Returns a string containing the ingredients, one per line, in the format "Material : ###.#", where 
	 * Material is the name of the material and ###.# is its quantity. The ingredients must appear in the order 
	 * in which they were added to the recipe.
	 */
	@Override
	public String toString() {
		StringBuffer ret=new StringBuffer();
		double quantita;
		
		for(String materiaP: this.ingredienti.keySet()) {
			quantita=this.ingredienti.get(materiaP);
			ret.append(materiaP + " : " + quantita + "\n");
		}
		return ret.toString();
	}
	
	
	
	
}
