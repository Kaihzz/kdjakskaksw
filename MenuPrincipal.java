package Caiobostabrancalindo;

public class MenuPrincipal {
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MenuPrincipal menu = new MenuPrincipal();
		int opcaoEscolhida;
		
		do {
			
			opcaoEscolhida = menu.exibeMenu();
			
			switch(opcaoEscolhida) {
			
			  case 1: {						  
				  menu.insereCarro();
				  break;
			  }			  
			  case 2: {
				  menu.locaCarro();
				  break;				  
			  }
			  case 3: {			
				  menu.devolveCarro();				  
				  break;				  
			  }
			  case 4: {
				  menu.solicitaRelatorioGeral();				  
				  break;
			  }
			  case 5: {
				  System.out.println("");
				  System.out.println("  Fim de Programa!!!");
				  break;
			  }
			  default: {
				  System.out.println("");
				  System.out.println("  Opção inválida!!! "
				  		+ "Digite outro número!!!\n");
				  break;
			  }	
			}			
		}
		while(opcaoEscolhida != 5);

	}

	private int exibeMenu() {
		System.out.println("");
		System.out.println("========== MENU DE OPÇÕES ====================");
		System.out.println("");
		System.out.println("  [ 1 ] - Inclusão de carro");
		System.out.println("  [ 2 ] - Locação de carros");
		System.out.println("  [ 3 ] - Devolução de carros");
		System.out.println("  [ 4 ] - Relatório Geral");
		System.out.println("  [ 5 ] - Sair");
		System.out.println("");
		System.out.println("==============================================");
		System.out.print("  Escolha uma opção: ");

		BibliotecaUtil biblioteca = new BibliotecaUtil();
		return biblioteca.leInteiro();
	}

	private void insereCarro() {
		CarroLogica logica = new CarroLogica();
		BibliotecaUtil biblioteca = new BibliotecaUtil();

		int identificador = logica.devolveProximoIdentificador();

		System.out.println("");
		System.out.println("============ CADASTRO DE CARROS ==============");
		System.out.println("");
		System.out.println("  Identificador: " + String.format("%04d", identificador));

		System.out.print("  Marca........: ");
		String marca = biblioteca.leString();

		System.out.print("  Modelo.......: ");
		String modelo = biblioteca.leString();

		System.out.print("  Categoria....: ");
		String categoria = biblioteca.leString();

		Carro carro = new Carro();

		carro.setIdentificador(identificador);
		carro.setMarca(marca);
		carro.setModelo(modelo);
		carro.setCategoria(categoria);
		carro.setLocated(false);

		logica.insereCarro(carro);

		System.out.println("");
		System.out.println("    --> CADASTRO FEITO COM SUCESSO!");
		System.out.println("");
		System.out.println("==============================================");
	}

	private void locaCarro() {
		CarroLogica logica = new CarroLogica();
		BibliotecaUtil biblioteca = new BibliotecaUtil();

		System.out.println("");
		System.out.println("============ Locação de carros ============");
		System.out.println("");
		System.out.print("  Digite identificador do carro: ");

		int identificador = biblioteca.leInteiro();

		int retorno = logica.alteraSituacaoCarro(identificador, true);

		System.out.println("");

		if(retorno == 1) {
			System.out.println("    --> CARRO (IDENTIFICADOR: " + identificador + " FOI LOCADO COM SUCESSO!");
		}
		else if(retorno == -1) {
			System.out.println("  Não há nenhum registro em nosso banco de dados!");
		}
		else if(retorno == -2) {
			System.out.println("  Sistema com problemas técnicos!");
		}
		else if(retorno == -3) {
			System.out.println("  Identificador não encontrado!");
		}
		else if(retorno == -4) {
			System.out.println("  Carro já está locado!");
		}

		System.out.println("");
		System.out.println("============================================");
	}

	private void devolveCarro() {
		CarroLogica logica = new CarroLogica();
		BibliotecaUtil biblioteca = new BibliotecaUtil();

		System.out.println("");
		System.out.println("============     Devolução de carros ============");
		System.out.println("");
		System.out.print("  Digite identificador do carro: ");

		int identificador = biblioteca.leInteiro();

		int retorno = logica.alteraSituacaoCarro(identificador, false);

		System.out.println("");

		if(retorno == 1) {
			System.out.println("    --> CARRO (IDENTIFICADOR: " + identificador + " FOI DEVOLVIDO COM SUCESSO!");
		}
		else if(retorno == -1) {
			System.out.println("  Não há nenhum registro em nosso banco de dados!");
		}
		else if(retorno == -2) {
			System.out.println("  Sistema com problemas técnicos!");
		}
		else if(retorno == -3) {
			System.out.println("  Identificador não encontrado!");
		}
		else if(retorno == -4) {
			System.out.println("  Carro não está emprestado!");
		}

		System.out.println("");
		System.out.println("============================================");
	}

	private void solicitaRelatorioGeral() {
		CarroLogica logica = new CarroLogica();
		BibliotecaUtil biblioteca = new BibliotecaUtil();

		System.out.println("");
		System.out.println("============     RELATÓRIO GERAL ==============");
		System.out.println("");
		System.out.println(" [ 1 ] - Relatório de todos os carros   ");
		System.out.println(" [ 2 ] - Relatório por identificador    ");
		System.out.println("");
		System.out.print("  Escolha opção de relatório: ");

		int opcao = biblioteca.leInteiro();

		String retorno = "";

		if(opcao == 1) {
			retorno = logica.listaTodosCarros();
		}
		else if(opcao == 2) {
			System.out.println("");
			System.out.print("  Digite o identificador: ");

			int identificador = biblioteca.leInteiro();

			retorno = logica.listaCarrosPorIdentificador(identificador);
		}

		System.out.println("");
		System.out.println("    =========== LISTA DE CARROS ===========");
		System.out.println("");

		if(retorno.equals("-1")) {
			System.out.println("      Não existe nenhum registro no banco de dados!!!");
		}
		else if(retorno.equals("-2")) {
			System.out.println("      Sistema com problemas técnicos!");
		}
		else if(retorno.equals("-3")) {
			System.out.println("      Este indentificador não existe em nosso banco de dados!!!");
		}
		else {
			System.out.print(retorno);
		}

		System.out.println("");
		System.out.println("    =======================================");
		System.out.println("");
		System.out.println("    --> RELATÓRIO REALIZADO COM SUCESSO!");
		System.out.println("");
		System.out.println("==============================================");
	}

}