package diet;

public class Prodotto implements NutritionalElement{
	/* Attributes of the PRODOTTO class */
	private String nome;
	private double calorie;
	private double proteine;
	private double carboidrati;
	private double grassi;
	
	/**
	 * Constructor
	 *
	 * @param nome the name of the product
	 * @param calorie product's energy content in kilocalories (kcal)
	 * @param proteine the amount of protein in the product
	 * @param carboidrati the amount of carbohydrates in the product
	 * @param grassi the amount of fat in the product
	 */
	public Prodotto(String nome, double calorie, double proteine, double carboidrati, double grassi) {
		this.nome = nome;
		this.calorie = calorie;
		this.proteine = proteine;
		this.carboidrati = carboidrati;
		this.grassi = grassi;
	}

	
	@Override
	public String getName() {
		return nome;
	}

	
	@Override
	public double getCalories() {
		return calorie;
	}

	
	@Override
	public double getProteins() {
		return proteine;
	}

	
	@Override
	public double getCarbs() {
		return carboidrati;
	}

	
	@Override
	public double getFat() {
		return grassi;
	}

	
	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Prodotto} class it must always return {@code false}:
	 * product does not express nutritional values per 100g
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return false;
	}
}

