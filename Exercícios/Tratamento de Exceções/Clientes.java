import java.util.Scanner;
import java.util.InputMismatchException;

public class Clientes {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String[] clientes = {"Ana Silva", null, "Carlos Souza"};
		
		for (;;) {
			System.out.print("Digite o código do cliente (0 a 2) ou -1 para sair: ");
			
			int codigo = 0;
			try{
				codigo = scan.nextInt();
			}catch(InputMismatchException e){
				System.out.println("Entrada inválida. Digite um número.");
				scan.nextLine();
				continue;
			}
			if (codigo == -1) break;
			
			try{
				System.out.printf("Cliente selecionado: %s\n\n", formatarNome(clientes, codigo));
			}catch(ArrayIndexOutOfBoundsException e){
				System.out.println("Índice fora do intervalo.");
			}catch(NullPointerException e){
				System.out.println("Referência nula.");
			}
		}
	}

	public static String formatarNome(String[] lista, int pos) {
		return lista[pos].toUpperCase();
	}
}
