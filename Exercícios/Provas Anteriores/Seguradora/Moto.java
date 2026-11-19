public class Moto extends Veiculo implements Seguro{
	private boolean partidaEletrica;
	
	public Moto(String modelo, int ano, double consumo, boolean partidaEletrica){
		super(modelo, ano, consumo);
		this.partidaEletrica = partidaEletrica;
	}
	
	@Override
	public double calcularCusto(double distancia, double precoCombustivel){
		return (distancia / getConsumo()) * precoCombustivel;
	}
	
	@Override
	public double calcularPremioSeguro(){
		return 800.0 + (2025 - getAno()) * 30.0;
	}
	
	@Override
	public String renovarSeguro(){
		return "Seguro da moto " + getModelo() + " renovado com sucesso!";
	}
}
