package soma;
import java.util.Scanner;

public class Somar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Por favor digite um número para ser somado");
		int numero = sc.nextInt();
		System.out.println("Por favor digite o segundo número para ser somado");
		int numero2 = sc.nextInt();
		int soma = 0;
		System.out.println("O total da soma é = " + "" + ( soma = (numero + numero2)) );
		

	}

}
