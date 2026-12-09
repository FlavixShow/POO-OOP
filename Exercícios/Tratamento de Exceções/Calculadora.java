import java.util.Scanner;

public class Calculadora {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int[] numeradores = {100, 250, 500};
		for (;;) {
			System.out.print("Digite o índice do numerador (0 a 2) ou 'sair': ");
			String entrada = scan.next();
			
			if (entrada.equalsIgnoreCase("sair")) break;
			
			int indice = 0;
			try{
				indice = Integer.parseInt(entrada);
			} catch (NumberFormatException e){
				System.out.println("Conversão impossível.");
				continue;
			}
			
			System.out.print("Digite o valor do divisor: ");
			
			int divisor = 0;
			try{
				divisor = Integer.parseInt(scan.next());
			}catch(NumberFormatException e){
				System.out.println("Conversão impossível.");
				continue;
			}
			
			try{
				int resultado = calcularDivisao(numeradores, indice, divisor);
				System.out.printf("Resultado: %d\n\n", resultado);
			} catch(ArrayIndexOutOfBoundsException e){
				System.out.println("Índice fora do intervalo.");
				continue;
			} catch(ArithmeticException e){
				System.out.println("Divisão por Zero.");
			}
		}
	}
	public static int calcularDivisao(int[] lista, int pos, int div) {
		return lista[pos] / div;
	}
}
