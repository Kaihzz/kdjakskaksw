
package trabalho003;

import java.util.ArrayList;
import java.util.List;

public class MenuVisao {

	public void exibeMenu() {

		// o armazenamento será temporário, pois não temos banco de dados neste exercício
		// nem simulação
		// o armazenamento das informações será feito no vetor de String abaixo,
		// listaNomes

		MenuVisao menu = new MenuVisao();
		List<String> listaNomes = new ArrayList<String>();

		int opcaoEscolhida;

		do {
			System.out.println("");
			System.out.println("========== MENU DE OPÇÕES DE MATRIZ UNIDIMENSIONAL ==========");
			System.out.println("");
			System.out.println("  [ 01 ] - Incluir um elemento na matriz");
			System.out.println("  [ 02 ] - Alterar um elemento da matriz");
			System.out.println("  [ 03 ] - Excluir um elemento das matriz");
			System.out.println("  [ 04 ] - Localizar um elemento na matriz");
			System.out.println("  [ 05 ] - Listar os elementos da matriz");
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

	// 01 - INCLUIR ELEMENTO


	public void IncluiElementoNaMatriz(List<String> listaNomes) {
		System.out.println("");
		System.out.println("========== Adição de elementos na Matriz ==========");
		System.out.println("");
		System.out.print("  Elemento........: ");

		String elemento = new BibliotecaUtil().leString();

		listaNomes.add(elemento);
		System.out.println("");
		System.out.println("  Inclusão feita com sucesso!!!");
	}

	// 02 - ALTERAR ELEMENTO

	public void alteraElementoNaMatriz(List<String> listaNomes) {
		System.out.println("");
		System.out.println("========== Alteração de elementos na Matriz ==========");
		System.out.println("");
		System.out.print("  Posição.........: ");

		int posicao = new BibliotecaUtil().leInteiro();

		if (posicao < 1 || posicao > listaNomes.size()) {
			System.out.println("");
			System.out.println("    Posição indefinida. O vetor possui apenas "
					+ listaNomes.size() + " posições!!!");

		} else {

			String elementoAnterior = listaNomes.get(posicao - 1);
			System.out.println("   Elemento anterior [ " + elementoAnterior + " ]");
			System.out.println("");
			System.out.print("  Elemento novo...: ");

			String elementoNovo = new BibliotecaUtil().leString();

			listaNomes.set(posicao - 1, elementoNovo);
			System.out.println("");
			System.out.println("  Alteração feita com sucesso!!!");
		}
	}

	// 03 - EXCLUIR ELEMENTO

	public void excluirElementoNaMatriz(List<String> listaNomes) {
		System.out.println("");
		System.out.println("========== Exclusão de elementos na Matriz ==========");
		System.out.println("");
		System.out.print("  Posição.........: ");

		int posicao = new BibliotecaUtil().leInteiro();

		if (posicao < 1 || posicao > listaNomes.size()) {
			System.out.println("");
			System.out.println("    Posição indefinida. O vetor possui apenas "
					+ listaNomes.size() + " posições!!!");

		} else {

			listaNomes.remove(posicao - 1);
			System.out.println("");
			System.out.println("  Exclusão feita com sucesso!!!");
		}
	}

	// 04 - LOCALIZAR ELEMENTO

	public void localizaElementoNaMatriz(List<String> listaNomes) {
		System.out.println("");
		System.out.println("========== Localização de elementos na Matriz ==========");
		System.out.println("");
		System.out.print("  Elemento.........: ");

		String elemento = new BibliotecaUtil().leString();

		int posicao = listaNomes.indexOf(elemento);

		if (posicao == -1) {
			System.out.println("");
			System.out.println("    Elemento não encontrado!!!");

		} else {
			System.out.println("");
			System.out.println("  O elemento foi localizado na posição "
					+ (posicao + 1) + "!!!");
		}
	}


	// 05 - LISTAR ELEMENTOS
	public void listaElementoNaMatriz(List<String> listaNomes) {
		System.out.println("");
		System.out.println("========== Listagem de elementos na Matriz ==========");

		if (listaNomes.isEmpty()) {
			System.out.println("");
			System.out.println("  Não há elementos na matriz unidimensional!!!");

		} else {

			// Listagem utilizando println
			System.out.println("");
			System.out.println("  Lista com println...............: " + listaNomes);

			// Listagem utilizando estrutura de repetição
	
			System.out.print("  Lista com estrutura de repetição: [");

			for (int i = 0; i < listaNomes.size(); i++) {

				System.out.print(listaNomes.get(i));

				if (i < listaNomes.size() - 1) {
					System.out.print(", ");
				}
			}

			System.out.println("]");
			System.out.println("");
			System.out.println("  Listagem feita com sucesso!!!");
		}
	}
}
