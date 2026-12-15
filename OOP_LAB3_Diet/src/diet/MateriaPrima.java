package diet;

public class MateriaPrima implements NutritionalElement{
	/* Attributes of the MATERIAPRIMA class */
	private String nome;
	private double calorie;
	private double proteine;
	private double carboidrati;
	private double grassi;
	
	/**
	 * Constructor
	 *
	 * @param nome the name of the raw material
	 * @param calorie the raw material's energy content in kilocalories (kcal)
	 * @param proteine the amount of protein in the raw material
	 * @param carboidrati the amount of carbohydrates in the raw material
	 * @param grassi the amount of fat in the raw material
	 */
	public MateriaPrima(String nome, double calorie, double proteine, double carboidrati, double grassi) {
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
	 * For the {@link MateriaPrima} class it must always return {@code true}:
	 * a raw material expresses nutritional values per 100g
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return true;
	}

}
