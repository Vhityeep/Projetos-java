import java.util.*;
public class DefinindoAreaCirculo {

	public static void main(String[] args) {
		Scanner infor  = new Scanner (System.in);
		int raio;
		
		System.out.print("digite o raio do círculo = ");
		raio = infor.nextInt();
		
		double area;
		double pi = Math.PI;
		double potencia  = Math.pow(raio, 2);
		
		area = pi * potencia;
		System.out.printf("A área do círculo é = %.2f", area);
		

	}

}
