public class Caminhao extends Veiculo implements Manutencao{
	private int carga;
	
	public Caminhao(String modelo, int ano, double consumo, int carga){
		super(modelo, ano, consumo);
		this.carga = carga;
	}
	
	@Override
	public double calcularCusto(double distancia, double precoCombustivel){
		return (distancia / getConsumo()) * precoCombustivel;
	}
	
	@Override
	public double custoManutencao(){
		return 1500.0 + (100.0 * (2025 - getAno()));
	}
	
	@Override
	public boolean precisaManutencao(int kmRodados){
		if(kmRodados > 20000){
			return true;
		}
		return false;
	}
}
