
package trabalho004;

import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class BibliotecaUtil {
	
	Scanner leitorT = new Scanner(System.in);	
	
	public BibliotecaUtil() {
		leitorT.useLocale(new Locale("pt", "BR"));
	}
	
	public int leInteiro() {
		
		int numero = leitorT.nextInt();
		leitorT.nextLine();
		return numero;
	}
	
	public double leReal() {
		return leitorT.nextDouble();
	}
	
	public String leString()  {
		return leitorT.nextLine();
	}
	
		 	
}
