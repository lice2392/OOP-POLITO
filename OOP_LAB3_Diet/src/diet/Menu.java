package diet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a complete menu.
 * 
 * It can be made up of both packaged products and servings of given recipes.
 *
 */
public class Menu implements NutritionalElement {
	/* Attributes of the MENU class */
	private String nome;
	private Food f;
	private Map<String, Double> ricette;
	private List<String> prodotti;
	
	/**
	 * Constructor
	 * @param nome menu's name
	 * @param f Food class containing the recipes and the products that compose it
	 */
	public Menu(String nome, Food f) {
		this.nome = nome;
		this.f = f;
		this.ricette=new HashMap<>();
		this.prodotti=new ArrayList<>();
	}
	
	
	/**
	 * Adds a given serving size of a recipe.
	 * The recipe is a name of a recipe defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param recipe the name of the recipe to be used as ingredient
	 * @param quantity the amount in grams of the recipe to be used
	 * @return the same Menu to allow method chaining
	 */
    public Menu addRecipe(String recipe, double quantity) {
		
		if(!this.ricette.containsKey(recipe)) {
			this.ricette.put(recipe, quantity);
		}
		else {
			this.ricette.replace(recipe, quantity);
		}
		return this;
	}

    
	/**
	 * Adds a unit of a packaged product.
	 * The product is a name of a product defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param product the name of the product to be used as ingredient
	 * @return the same Menu to allow method chaining
	 */
    public Menu addProduct(String product) {
    	if(!this.prodotti.contains(product)) {
    		this.prodotti.add(product);
    	}
		return this;
	}

    
	@Override
	public String getName() {
		return nome;
	}

	
	/**
	 * Total KCal in the menu
	 */
	@Override
	public double getCalories() {
		double totCalProd=0, totCalRec=0, quantita;
		Prodotto p;
		Recipe r;
		
		// Calculates the total calories of all products in the menu
		for(String prodotto: this.prodotti) {
			p=(Prodotto)f.getProduct(prodotto);
			totCalProd+=p.getCalories();
		}
		
		// Calculates the total real calories of all recipes in the menu
		for(String ricetta: this.ricette.keySet()) {
			r=(Recipe)f.getRecipe(ricetta);
			quantita=this.ricette.get(ricetta);
			totCalRec+=((r.getCalories()*quantita)/100.0);
		}
		return totCalProd+totCalRec;
	}

	
	/**
	 * Total proteins in the menu
	 */
	@Override
	public double getProteins() {
		double totProtProd=0, totProtRec=0, quantita;
		Prodotto p;
		Recipe r;
		
		// Calculates the total proteins of all products in the menu
		for(String prodotto: this.prodotti) {
			p=(Prodotto)f.getProduct(prodotto);
			totProtProd+=p.getProteins();
		}
		
		// Calculates the total real proteins of all recipes in the menu
		for(String ricetta: this.ricette.keySet()) {
			r=(Recipe)f.getRecipe(ricetta);
			quantita=this.ricette.get(ricetta);
			totProtRec+=((r.getProteins()*quantita)/100.0);
		}
		return totProtProd+totProtRec;
	}

	
	/**
	 * Total carbs in the menu
	 */
	@Override
	public double getCarbs() {
		double totCarbsProd=0, totCarbsRec=0, quantita;
		Prodotto p;
		Recipe r;
		
		// Calculates the total carbs of all products in the menu
		for(String prodotto: this.prodotti) {
			p=(Prodotto)f.getProduct(prodotto);
			totCarbsProd+=p.getCarbs();
		}
		
		// Calculates the total real carbs of all recipes in the menu
		for(String ricetta: this.ricette.keySet()) {
			r=(Recipe)f.getRecipe(ricetta);
			quantita=this.ricette.get(ricetta);
			totCarbsRec+=((r.getCarbs()*quantita)/100.0);
		}
		return totCarbsProd+totCarbsRec;
	}

	
	/**
	 * Total fats in the menu
	 */
	@Override
	public double getFat() {
		double totFatProd=0, totFatRec=0, quantita;
		Prodotto p;
		Recipe r;
		
		// Calculates the total fats of all products in the menu
		for(String prodotto: this.prodotti) {
			p=(Prodotto)f.getProduct(prodotto);
			totFatProd+=p.getFat();
		}
		
		// Calculates the total real fats of all recipes in the menu
		for(String ricetta: this.ricette.keySet()) {
			r=(Recipe)f.getRecipe(ricetta);
			quantita=this.ricette.get(ricetta);
			totFatRec+=((r.getFat()*quantita)/100.0);
		}
		return totFatProd+totFatRec;
	}

	
	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Menu} class it must always return {@code false}:
	 * nutritional values are provided for the whole menu.
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return false;
	}
}