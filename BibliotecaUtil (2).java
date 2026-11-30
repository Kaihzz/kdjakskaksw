package trabalho003;

import java.util.Locale;
import java.util.Scanner;

public class BibliotecaUtil {

	Scanner leitorT = new Scanner(System.in);
	
	public BibliotecaUtil() {
		leitorT.useLocale(Locale.forLanguageTag("pt-BR"));
	}
	
	public int leInteiro() {
		return leitorT.nextInt();
	}
	
	public String leString() {
		String texto = leitorT.nextLine();
		
		if(texto.isEmpty()) {
			texto = leitorT.nextLine();
		}
		
		return texto;
	}
}
