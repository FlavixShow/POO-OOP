public class Carro extends Veiculo implements Seguro, Manutencao{
	private boolean arCondicionado;
	
	public Carro(String modelo, int ano, double consumo, boolean arCondicionado){
		super(modelo, ano, consumo);
		this.arCondicionado = arCondicionado;
	}
	
	@Override
	public double calcularCusto(double distancia, double precoCombustivel){
		if(arCondicionado){
			return ((distancia / getConsumo()) * precoCombustivel) * 1.1;
		}
		return (distancia / getConsumo()) * precoCombustivel;
	}
	
	@Override
	public double custoManutencao(){
		return 500.0 + 50.0 * (2025 - getAno());
	}
	
	@Override
	public boolean precisaManutencao(int kmRodados){
		if(kmRodados > 10000){
			return true;
		}
		return false;
	}
	
	@Override
	public double calcularPremioSeguro(){
		return 2000.0 + (2025 - getAno()) * 50.0;
	}
	
	@Override
	public String renovarSeguro(){
		return "Seguro do carro " + getModelo() + " renovado com sucesso!" + getAno() + getConsumo();
	}
}
