package Caiobostabrancalindo;

import java.util.Scanner;

public class BibliotecaUtil {
	
	Scanner leitorT = new Scanner(System.in);
	
	public int leInteiro() {
		int retorno = leitorT.nextInt();
		leitorT.nextLine();
		return retorno;
	}
	
	public double leReal() {
		double retorno = leitorT.nextDouble();
		leitorT.nextLine();
		return retorno;
	}
	
	public String leString()  {
		return leitorT.nextLine();
	}

}