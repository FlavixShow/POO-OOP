public abstract class Veiculo{
	private String modelo;
	private int ano;
	private double consumo;
	
	public Veiculo(String modelo, int ano, double consumo){
		this.modelo = modelo;
		this.ano = ano;
		this.consumo = consumo;
	}
	
	public abstract double calcularCusto(double distancia, double precoCombustivel);
	
	
	public String getModelo(){
		return modelo;
	}
	public void setModelo(String modelo){
		this.modelo = modelo;
	}
	public int getAno(){
		return ano;
	}
	public void setAno(int ano){
		this.ano = ano;
	}
	public Double getConsumo(){
		return consumo;
	}
	public void setConsumo(Double consumo){
		this.consumo = consumo;
	}
	
}
