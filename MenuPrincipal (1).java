package trabalho002;

		import java.time.LocalDate;
		import java.time.format.DateTimeFormatter;

		public class MenuPrincipal {

			public static void main(String[] args) {
				// TODO Auto-generated method stub

				MenuPrincipal menu = new MenuPrincipal();
				int opcaoEscolhida;

				do {

					opcaoEscolhida = menu.exibeMenu();

					switch (opcaoEscolhida) {

					case 1: {
						menu.inserePessoa();
						break;
					}
					case 2: {
						menu.alteraPessoa();
						break;
					}
					case 3: {
						menu.excluiPessoa();
						break;
					}
					case 4: {
						menu.solicitaRelatorio();
						break;
					}
					case 5: {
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
				} while (opcaoEscolhida != 5);

			}

			BibliotecaUtil biblioteca = new BibliotecaUtil();
			PessoaLogica logica = new PessoaLogica();

			public int exibeMenu() {
				System.out.println("");
				System.out.println("========== MENU DE OPÇÕES ====================");
				System.out.println("");
				System.out.println(" [ 1 ] - Inclusão de pessoas");
				System.out.println(" [ 2 ] - Alteração de pessoas");
				System.out.println(" [ 3 ] - Exclusão de pessoas");
				System.out.println(" [ 4 ] - Relatório Geral");
				System.out.println(" [ 5 ] - Sair");
				System.out.println("");
				System.out.println("==============================================");
				System.out.print(" Escolha uma opção: ");
				
				return biblioteca.leInteiro();
			
			}
			
			public void inserePessoa() {
				System.out.println("");
				System.out.println("============ CADASTRO DE PESSOAS ==============");
				System.out.println("");

				Pessoa pessoa = new Pessoa();

				int identificador = logica.devolveProximoIdentificador();

				System.out.printf(" Identificador.....: %04d%n", identificador);
				pessoa.setIdentificador(identificador);
			

				biblioteca.leString();

				System.out.print(" Nome..............: ");
				String nome = biblioteca.leString();
				pessoa.setNome(nome);

				System.out.print(" CPF...............: ");
				String cpf = biblioteca.leString();
				pessoa.setCPF(cpf);

				System.out.print(" Data de Nascimento: ");
				String data = biblioteca.leString();

				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				LocalDate dataNascimento = LocalDate.parse(data, dtf);
				pessoa.setDataNascimento(dataNascimento);

				int retorno = logica.inserePessoa(pessoa);

				if (retorno == 1) {
					System.out.println(" --> CADASTRO FEITO COM SUCESSO!");
				}
				else if (retorno == -2) {
					System.out.println(" --> CPF INVÁLIDO!");
				}
				else if (retorno == -3) {
					System.out.println(" --> CPF JÁ CADASTRADO!");
				}
				else if (retorno == -1) {
					System.out.println(" --> PROBLEMAS TÉCNICOS NO BANCO DE DADOS!");
				}

				System.out.println("=================================================");
				System.out.println("");
			}

			public void alteraPessoa() {
				System.out.println("");
				System.out.println("============ ALTERAÇÃO DE PESSOAS");
				System.out.println("==============");
				biblioteca.leString();

				System.out.print(" Digite CPF: ");
				String cpf = biblioteca.leString();
				System.out.println("");
				Pessoa pessoa = logica.repositorio.listaPessoasPorCPF1(cpf);

				if (pessoa.getIdentificador() == -2) {
					System.out.println("    --> NÃO EXISTE DADOS CADASTRADO EM NOSSO");
					System.out.println("BANCO DE DADOS!");
					System.out.println("");
					System.out.println("    =================================================");
					System.out.println("==");
					return;
				}

				if (pessoa.getIdentificador() == -1) {
					System.out.println("   --> NÃO EXISTE DADOS CADASTRADO EM NOSSO BANCO DE DADOS!");
					System.out.println("    =================================================");
					System.out.println("==");
					return;
				}

				if (pessoa.getIdentificador() == -3) {
					System.out.println(" --> PROBLEMAS TÉCNICOS NO BANCO DE DADOS!");
					System.out.println("=================================================");
					System.out.println("");
					return;
				}

				System.out.println(" Nome..............: " + pessoa.getNome());

				System.out.println(" Mudar nome para...: ");
				String novoNome = biblioteca.leString();
				pessoa.setNome(novoNome);

				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

				System.out.print(" Data de nascimento: "
						+ pessoa.getDataNascimento().format(dtf));

				System.out.print(" Mudar data para...: ");
				String novaData = biblioteca.leString();

				pessoa.setDataNascimento(LocalDate.parse(novaData, dtf));

				int retorno = logica.alteraPessoa(pessoa);

				if (retorno == 1) {
					System.out.println(" --> ALTERAÇÃO FEITA COM SUCESSO!");
				}
				else if (retorno == -2) {
					System.out.println("   --> NÃO EXISTE DADOS CADASTRADO EM NOSSO BANCO DE DADOS!");
				}
				else {
					System.out.println(" --> PROBLEMAS TÉCNICOS NO BANCO DE DADOS!");
				}

				System.out.println("    =================================================");
			}

			public void excluiPessoa() {
				System.out.println("");
				System.out.println("============ EXCLUSÃO DE PESSOAS ===============");
				System.out.println("");

				biblioteca.leString();

				System.out.print(" Digite CPF: ");
				String cpf = biblioteca.leString();

				Pessoa pessoa = logica.repositorio.listaPessoasPorCPF1(cpf);

				if (pessoa.getIdentificador() == -2) {
					System.out.println("    --> NÃO EXISTE DADOS CADASTRADO EM NOSSO");
					System.out.println("BANCO DE DADOS!");
					System.out.println("    =================================================");
					System.out.println("==");
					return;
				}

				if (pessoa.getIdentificador() == -1) {
					System.out.println("    --> NÃO EXISTE DADOS CADASTRADO EM NOSSO");
					System.out.println("BANCO DE DADOS!");
					System.out.println("    =================================================");
					System.out.println("==");
					return;
				}

				if (pessoa.getIdentificador() == -3) {
					System.out.println(" --> PROBLEMAS TÉCNICOS NO BANCO DE DADOS!");
					System.out.println("");
					System.out.println("=================================================");
					System.out.println("==");
					return;
				}

				int retorno = logica.excluiPessoa(pessoa);

				if (retorno == 1) {
					System.out.println(" --> EXCLUSÃO FEITA COM SUCESSO!");
					System.out.println("");
				}
				else if (retorno == -2) {
					System.out.println("    --> NÃO EXISTE DADOS CADASTRADO EM NOSSO");
					System.out.println("BANCO DE DADOS!");
				}
				else {
					System.out.println(" --> PROBLEMAS TÉCNICOS NO BANCO DE DADOS!");
					System.out.println("");
				}

				System.out.println("    =================================================");
			}

			public void solicitaRelatorio() {
				System.out.println("");
				System.out.println("============ RELATÓRIO GERAL ==============");
				System.out.println("");
				System.out.println(" [ 1 ] - Relatório de todas as pessoas");
				System.out.println(" [ 2 ] - Relatório por CPF");
				System.out.println(" [ 3 ] - Relatório dos aniversariantes");
				System.out.println("");
				System.out.print(" Escolha opção de relatório: ");
				System.out.print("");

				int opcao = biblioteca.leInteiro();

				switch (opcao) {

				case 1: {
					relatorioTodasPessoas();
					break;
				}

				case 2: {
					relatorioPorCPF();
					break;
				}

				case 3: {
					relatorioAniversariantes();
					break;
				}

				default: {
					System.out.println(" --> Opção inválida!");
					System.out.println("");
					System.out.println("==============================================");
					System.out.println("");
					break;
				}
				}
			}

			public void relatorioTodasPessoas() {
				System.out.println("");
				System.out.println("    =========== LISTA DE PESSOAS ==========");
				System.out.println("");
				String retorno = logica.listaPessoas();

				if (retorno.equals("-2") || retorno.equals("")) {
					System.out.println("    Nenhum dado foi encontrado no banco de dados");
					
				}
				else if (retorno.equals("-1")) {
					System.out.println(" Problemas técnicos no banco de dados");
				}
				else {
					System.out.print(retorno);
				}

				System.out.println("    =======================================");
				System.out.println("");
				System.out.println(" --> RELATÓRIO REALIZADO COM SUCESSO!");
				System.out.println("==============================================");
			
			}

			public void relatorioPorCPF() {

				biblioteca.leString();

				System.out.print(" Digite o identificador: ");
				String cpf = biblioteca.leString();
				System.out.println("");
				System.out.println("=========== LISTA DE PESSOAS ===========");
				System.out.println("");

				String retorno = logica.listaPessoasPorCPF(cpf);

				if (retorno.equals("-2") || retorno.equals("")) {
					if (retorno.equals("")) {
						System.out.println(" CPF não encontrado!");
					}
					else {
						System.out.println("    Nenhum dado foi encontrado no banco de dados");
					
					}
				}
				else if (retorno.equals("-1")) {
					System.out.println(" Problemas técnicos no banco de dados");
					System.out.println("");
				}
				else {
					System.out.print(retorno);
				}

				System.out.println("    ======================================");
				System.out.println("");
				System.out.println(" --> RELATÓRIO REALIZADO COM SUCESSO!");
				System.out.println("");
				System.out.println("==============================================");
				System.out.println("");
			}

			public void relatorioAniversariantes() {
				System.out.println("");
				System.out.println( "    =========== LISTA DE ANIVERSARIANTES ");
				System.out.println("===========");

				LocalDate hoje = LocalDate.now();

				String retorno = logica.listaPessoasPorDataNasc(hoje);

				if (retorno.equals("-2") || retorno.equals("")) {
					System.out.println("    Nenhum dado foi encontrado no banco de dados");
				}
				else if (retorno.equals("-1")) {
					System.out.println(" Problemas técnicos no banco de dados");
				}
				else {
					System.out.print(retorno);
				}

				System.out.println("    =======================================");
				System.out.println("");
				System.out.println("    --> RELATÓRIO REALIZADO COM SUCESSO!");
				System.out.println("");
				System.out.println("==============================================");
			}
		}
