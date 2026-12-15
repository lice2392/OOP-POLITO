package diet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;

/**
 * Facade class for the diet management.
 * It allows defining and retrieving raw materials and products.
 *
 */
public class Food {
	/* Attributes of the FOOD class */
	private TreeMap<String, MateriaPrima> materiePrime = new TreeMap<>();
	private TreeMap<String, Prodotto> prodotti = new TreeMap<>();
	private TreeMap<String, Recipe> ricette = new TreeMap<>();
	private TreeMap<String, Menu> menus = new TreeMap<>();
	
	/**
	 * Define a new raw material.
	 * The nutritional values are specified for a conventional 100g quantity
	 * @param name unique name of the raw material
	 * @param calories calories per 100g
	 * @param proteins proteins per 100g
	 * @param carbs carbs per 100g
	 * @param fat fats per 100g
	 */
	public void defineRawMaterial(String name, double calories, double proteins, double carbs, double fat) {
		MateriaPrima m = new MateriaPrima(name, calories, proteins, carbs, fat);
		this.materiePrime.put(name, m);
	}

	
	/**
	 * Retrieves the collection of all defined raw materials
	 * @return collection of raw materials though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> rawMaterials() {
		List<NutritionalElement> ret = new ArrayList<>(this.materiePrime.values());
		return ret;
	}

	
	/**
	 * Retrieves a specific raw material, given its name
	 * @param name  name of the raw material
	 * @return  a raw material though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getRawMaterial(String name) {
		return (NutritionalElement)this.materiePrime.get(name);
	}

	
	/**
	 * Define a new packaged product.
	 * The nutritional values are specified for a unit of the product
	 * @param name unique name of the product
	 * @param calories calories for a product unit
	 * @param proteins proteins for a product unit
	 * @param carbs carbs for a product unit
	 * @param fat fats for a product unit
	 */
	public void defineProduct(String name, double calories, double proteins, double carbs, double fat) {
		Prodotto p = new Prodotto(name, calories, proteins, carbs, fat);
		this.prodotti.put(name, p);
	}

	
	/**
	 * Retrieves the collection of all defined products
	 * @return collection of products though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> products() {
		List<NutritionalElement> ret = new ArrayList<>(this.prodotti.values());
		return ret;
	}

	
	/**
	 * Retrieves a specific product, given its name
	 * @param name  name of the product
	 * @return  a product though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getProduct(String name) {
		return (NutritionalElement)this.prodotti.get(name);
	}

	
	/**
	 * Creates a new recipe stored in this Food container.
	 *  
	 * @param name name of the recipe
	 * @return the newly created Recipe object
	 */
	public Recipe createRecipe(String name) {
		Recipe r=new Recipe(name, this);
		this.ricette.put(name, r);
		return r;
	}
	
	
	/**
	 * Retrieves the collection of all defined recipes
	 * @return collection of recipes though the {@link NutritionalElement} interface
	 */
	public Collection<NutritionalElement> recipes() {
		List<NutritionalElement> ret = new ArrayList<>(this.ricette.values());
		return ret;
	}

	
	/**
	 * Retrieves a specific recipe, given its name
	 * @param name  name of the recipe
	 * @return  a recipe though the {@link NutritionalElement} interface
	 */
	public NutritionalElement getRecipe(String name) {
		return (NutritionalElement)this.ricette.get(name);
	}

	
	/**
	 * Creates a new menu
	 * 
	 * @param name name of the menu
	 * @return the newly created menu
	 */
	public Menu createMenu(String name) {
		Menu m = new Menu(name, this);
		this.menus.put(name, m);
		return m;
	}
}