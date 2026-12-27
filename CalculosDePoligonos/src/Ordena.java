import java.util.*;
public class Ordena {

	public static void main(String[] args) {
		Scanner infor = new Scanner (System.in);
		int x, y;
		
		System.out.println("digite o valor de X = ");
		x = infor.nextInt();
		System.out.println("digite o valor de Y = ");
		y = infor.nextInt();
		
		if (x > y) {
			System.out.print(y);
			System.out.print(" , "+x);			
		} else {
			System.out.print(x);
			System.out.print(" , "+y);

		}
	}

}
