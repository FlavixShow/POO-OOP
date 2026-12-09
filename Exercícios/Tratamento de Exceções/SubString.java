import java.util.Scanner;

public class SubString {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		for (;;) {
			System.out.print("Digite o tamanho do lote ou 'fim' para encerrar: ");
			String entrada = scan.next();
			
			if (entrada.equalsIgnoreCase("fim")) break;
			
			int tamanho = 0;
			try{
				tamanho = Integer.parseInt(entrada);
			}catch(NumberFormatException e){
				System.out.println("Conversão impossível.");
				continue;
			}
			
			int[] lote;
			try{
				lote = criarLote(tamanho);
			}catch(NegativeArraySizeException e){
				System.out.println("Valor Inválido. Deve ser maior que Zero.");
				continue;
			}
			
			System.out.print("Digite o código do produto (mínimo 4 caracteres): ");
			String codigoProduto = scan.next();
			
			try{
				System.out.printf("Lote de %d posições | Prefixo: %s\n\n", lote.length,
				extrairPrefixo(codigoProduto));
			}catch(StringIndexOutOfBoundsException e){
				System.out.println("Mínimo de 4 caractéres.");
			}
		}
	}
	public static int[] criarLote(int qtd) {
		return new int[qtd];
	}
	public static String extrairPrefixo(String texto) {
		return texto.substring(0, 4).toUpperCase();
	}
}
