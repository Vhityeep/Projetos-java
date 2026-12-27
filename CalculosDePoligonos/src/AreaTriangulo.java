import java.util.*;
public class AreaTriangulo {

	public static void main(String[] args) {
		Scanner infor  = new Scanner (System.in);
		double base, altura;
		
		System.out.print("digite a base do triângulo = ");
		base = infor.nextDouble();
		System.out.print("digite a altura do triângulo = ");
		altura = infor.nextDouble();
		
		double area = base * altura / 2;
		System.out.printf("A área do triângulo é = %.2f", area);
		
	}

}
