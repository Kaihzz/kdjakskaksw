package trabalho004;

import java.util.ArrayList;
import java.util.List;

import trabalho004.BibliotecaUtil;

public class MenuVisao {
	
		BibliotecaUtil leitor =  new BibliotecaUtil();
		
	
	public void IncluiElementoNaMatriz(List<Pessoa> listaNomes) {
		
			
		
		System.out.println("\n========== Adição de pessoas na Matriz ==========\n");
		
		Pessoa pessoa = new Pessoa();
		
		System.out.print("  Identificador........: ");
		int id = leitor.leInteiro();
		pessoa.setIdentificador(id);
		
		System.out.print("  nome.................: ");
		String nome = leitor.leString();
		pessoa.setNome(nome);
		
		
		listaNomes.add(pessoa);
		
		System.out.println("\n  Inclusão feita com sucesso!!!\n");
		   		
	}
	public void alteraElementoNaMatriz(List<Pessoa> listaNomes) {
		
		System.out.println("\n========== Alteração de elementos na Matriz ==========\n");

		System.out.print("  Posição.........: ");
		int posicao = leitor.leInteiro();

		if (posicao < 1 || posicao > listaNomes.size()) {

			System.out.println("\n    Posição indefinida. O vetor possui apenas " + listaNomes.size() + " posições!!!\n");

		} else {
			
			Pessoa pessoa = listaNomes.get(posicao - 1);
			
			System.out.println("    Elemento anterior [ id = " + pessoa.getIdentificador() + " nome = " + pessoa.getNome() + " ]\n");
				
			System.out.println("  Alterar para:");
			System.out.print("    id..............: ");
			int id = leitor.leInteiro();
			pessoa.setIdentificador(id);
			
			
			System.out.print("    nome............: ");
			String nome = leitor.leString();
			pessoa.setNome(nome);

			System.out.println("\n  Alteração feita com sucesso!!!\n");
		}
	}
	public void excluirElementoNaMatriz(List<Pessoa> listaNomes) {
		
		System.out.println("\n========== Exclusão de elementos na Matriz ==========\n");

		System.out.print("  Posição.........:  ");
		int posicao = leitor.leInteiro();

		if (posicao < 1 || posicao > listaNomes.size()) {
			System.out
					.println("\n    Posição indefinida. O vetor possui apenas " + listaNomes.size() + " posições!!!\n");
		} else {
			listaNomes.remove(posicao - 1);

			System.out.println("\n  Exclusão feita com sucesso!!!\n");
		}
		
	}
	public void localizaElementoNaMatriz(List<Pessoa> listaNomes) {
		
		System.out.println("\n========== Localização de elementos na Matriz ==========\n");
		
		System.out.print("  Nome.........: ");
		String nome = leitor.leString();
		
		boolean nomeEncontrado = false;
			
			for(int i = 0; i < listaNomes.size(); i++) {
				
				Pessoa pessoa = listaNomes.get(i);
				
				
				 
				if (pessoa.getNome().equalsIgnoreCase(nome)) {
					
					nomeEncontrado = true;
					
					System.out.println("\n  Posição......: " + (i + 1));
					System.out.println("  identificador: " + pessoa.getIdentificador());
					System.out.println("  nome.........: " + pessoa.getNome());
					System.out.println("");
				}	
		    }
			
			if(!nomeEncontrado) {
				System.out.println("\n    Elemento não encontrado!!!\n");
			}
		
	}
	
	public void listaElementoNaMatriz(List<Pessoa> listaNomes) {
		
		System.out.println("\n========== Listagem de elementos na Matriz ==========\n");
		
		for(int i = 0; i < listaNomes.size(); i++) {
			
			Pessoa pessoa = listaNomes.get(i);
			
			System.out.println("  id..: " + pessoa.getIdentificador() );
			System.out.println("  nome: " + pessoa.getNome());
			
			System.out.println("");
		}
		
		System.out.println("  Listagem feita com sucesso!!!\n");
	
	}
			
	
	public void exibeMenu() {
		
		//o armazenamento será temporário, pois não temos banco de dados neste exercício
		//nem simulação
		//o armazenamento das informações erá feito no vetor de String abaixo,
		//listaNomes
		
		MenuVisao menu = new MenuVisao();
		List<Pessoa> listaNomes = new ArrayList<Pessoa>();
		
		int opcaoEscolhida; 
		
		do {
		
		System.out.println("========== MENU DE OPÇÕES DE MATRIZ UNIDIMENSIONAL ==========");
		System.out.println("");
		System.out.println("  [ 01 ] - Incluir uma pessoa na matriz");
		System.out.println("  [ 02 ] - Alterar uma pessoas da matriz");
		System.out.println("  [ 03 ] - Excluir uma pessoas da matriz");
		System.out.println("  [ 04 ] - Localizar uma pessoa na matriz");
		System.out.println("  [ 05 ] - Listar pessoas do sistema");
		System.out.println("  [ 06 ] - Sair");
		System.out.println("");
		System.out.println("==============================================");
		System.out.print("  Escolha uma opção: ");
		opcaoEscolhida = new BibliotecaUtil().leInteiro(); 
		
		switch (opcaoEscolhida) {

		case 1: {
			menu.IncluiElementoNaMatriz(listaNomes);
			break;
		}
		case 2: {
			menu.alteraElementoNaMatriz(listaNomes);
			break;
		}
		case 3: {
			menu.excluirElementoNaMatriz(listaNomes);
			break;
		}
		case 4: {
			menu.localizaElementoNaMatriz(listaNomes);
			break;
		}
		case 5: {
			menu.listaElementoNaMatriz(listaNomes);
			break;
		}
		case 6: {
			System.out.println("");
			System.out.println("  Fim de Programa!!!");
			break;
		}
		default: {
			System.out.println("");
			System.out.println("  Opção inválida!!! " + "Digite outro número!!!\n");
			break;
		}
		}
		
	} while (opcaoEscolhida != 6);

}

}
