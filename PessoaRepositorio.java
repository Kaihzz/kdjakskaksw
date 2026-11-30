package trabalho002;
	import java.io.BufferedReader;
	import java.io.BufferedWriter;
	import java.io.FileNotFoundException;
	import java.io.FileReader;
	import java.io.FileWriter;
	import java.io.IOException;
	import java.nio.charset.StandardCharsets;
	import java.time.LocalDate;
	import java.time.format.DateTimeFormatter;
	import java.util.ArrayList;
	import java.util.List;

	public class PessoaRepositorio {

		DateTimeFormatter dtfBrasil = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		public int inserePessoa(Pessoa pessoa, boolean append) {
			
			try {
				BufferedWriter fw = new BufferedWriter
						(new FileWriter("./pessoas.txt", StandardCharsets.UTF_8, append));
				
				String linha = 
					pessoa.getIdentificador() + ";" + pessoa.getNome() + ";" +
				    pessoa.getCPF() + ";" + pessoa.getDataNascimento().format(dtfBrasil);
				
				fw.write(linha);
				fw.newLine();
				fw.flush();			
				//Inserção realizada com sucesso
				return 1;
			} catch (IOException e) {
				//problemas técnicos no banco de dados
				return -1;
			}		
		}

		public List<List<String>> listaPessoasDoArquivoNaMemoria() throws IOException {
			
			BufferedReader fr = new BufferedReader(new FileReader("./pessoas.txt"));
			
			String linha = "";
			
			List<List<String>> retorno = new ArrayList<>();
			
			while((linha = fr.readLine()) != null) {
								
				retorno.add(new ArrayList<String>(List.of(linha.split(";"))));
				
			}
			
			//retorno null -> não há informações no banco de dados
			//<> null -> há informações no banco de dados
			return retorno;
		}

		public int alteraPessoasDoArquivoNaMemoria(List<List<String>> lista, Pessoa p){
			
			DateTimeFormatter dfb = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			
			for(int cont = 0; cont < lista.size(); cont++) {
				
				if(Integer.parseInt(lista.get(cont).get(0)) == 
						p.getIdentificador()) {
					
					lista.get(cont).set(1, p.getNome());
					lista.get(cont).set(3, p.getDataNascimento().format(dfb));				
					//retornou sucesso
					return 1;
				}
				
			}
			
			//identificador inválido
			return -1;
		}

		public int excluiPessoasDoArquivoNaMemoria(List<List<String>> lista, Pessoa p){
			
			DateTimeFormatter dfb = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			
			for(int cont = 0; cont < lista.size(); cont++) {
				
				if(Integer.parseInt(lista.get(cont).get(0)) == 
						p.getIdentificador()) {
					
					lista.remove(cont);
					return 1;
				}
				
			}
			
			//identificador inválido
			return -1;
		}


		public int insereDadosDaMemoriaNoArquivo(List<List<String>> listaDados) throws IOException {
						
			BufferedWriter fw = new BufferedWriter
					(new FileWriter("./pessoas.txt", StandardCharsets.UTF_8, false));
			
			String linha = "";
			
			for(List<String> listaT : listaDados) {
							
				linha = String.join(";", listaT);									
				fw.write(linha);
				fw.newLine();												
			}
			
			fw.flush();
			//retornou com sucesso
			return 1;
					
		}

		public int devolveProximoIdentificador() {
			
			try {
				BufferedReader fw = new BufferedReader
						(new FileReader("./pessoas.txt", StandardCharsets.UTF_8));
				
				String linha = "";
				int contador = 1;
				
				while((linha = fw.readLine()) != null) {
					
					List<String> lista = List.of(linha.split(";"));
					contador = Integer.parseInt(lista.get(0));
					
				}
				
				return ++contador;
				
			} catch (FileNotFoundException e) {
				//não tem informações no banco de dados
				return 1;
			} catch (IOException e) {			
				//problemas técnicos
				return -1;
			}
					
		}	

		public int alteraPessoa(Pessoa pessoa) {
			
			try {
				
				List<List<String>> listaDados = new ArrayList<>(listaPessoasDoArquivoNaMemoria());
						
				
				int retorno = alteraPessoasDoArquivoNaMemoria(listaDados, pessoa);
				
				if(retorno == -1) {
					//identificador não encontrado
					return -2;
				}
				else {
					insereDadosDaMemoriaNoArquivo(listaDados);
				}
							
				//Inserção realizada com sucesso
				return 1;
			} catch (IOException e) {
				//problemas técnicos no banco de dados
				return -1;
			}		
		}

		public int excluiPessoa(Pessoa pessoa) {
			
			try {
				
				List<List<String>> listaDados = new ArrayList<>(listaPessoasDoArquivoNaMemoria());
						
				
				int retorno = excluiPessoasDoArquivoNaMemoria(listaDados, pessoa);
				
				if(retorno == -1) {
					//identificador não encontrado
					return -2;
				}
				else {
					insereDadosDaMemoriaNoArquivo(listaDados);
				}
							
				//Inserção realizada com sucesso
				return 1;
			} catch (IOException e) {
				//problemas técnicos no banco de dados
				return -1;
			}		
		}	
		
		public String listaPessoas() {		
			
			try {
				BufferedReader fr = new BufferedReader(new FileReader("./pessoas.txt", 
						StandardCharsets.UTF_8));
				
				String linha = "";
				String retorno = "";
				
				while((linha = fr.readLine()) != null) {
					
					List<String> lista = List.of(linha.split(";"));
					
					retorno += "    [ id: " + lista.get(0) + "; " +
							"nome: " + lista.get(1) + "; CPF: " +
							new BibliotecaUtil().formataCPF(lista.get(2)) + "; Nasc: " + 
							lista.get(3) + " ]\n";
															
				}
				return retorno;			
				
			} 
			catch (FileNotFoundException e) {
				//não tem dados no arquivo.
				return "-2";
			}
			
			catch (IOException e) {
				//Problemas Técnicos
				return "-1";
			}
				
		}

		public String listaPessoasPorCPF(String CPF) {		
			
			try {
				BufferedReader fr = new BufferedReader(new FileReader("./pessoas.txt", 
						StandardCharsets.UTF_8));
				
				String linha = "";
				String retorno = "";
				
				while((linha = fr.readLine()) != null) {
					
					List<String> lista = List.of(linha.split(";"));
					
					if(lista.get(2).equals(CPF)) {
					
						retorno += "    [ id: " + lista.get(0) + "; " +
								"nome: " + lista.get(1) + " CPF: " +
								new BibliotecaUtil().formataCPF(lista.get(2)) + " ; Nasc: " + 
								lista.get(3) + " ]\n";
						
						break;
					
					}
															
				}
				
				//retorno = "" -> não tem CPF
				return retorno;			
				
			} 
			catch (FileNotFoundException e) {
				//não tem dados no arquivo.
				return "-2";
			}
			
			catch (IOException e) {
				//Problemas Técnicos
				return "-1";
			}
							
		}

		public Pessoa listaPessoasPorCPF1(String CPF) {		
			
			try {
				BufferedReader fr = new BufferedReader(new FileReader("./pessoas.txt", 
						StandardCharsets.UTF_8));
				
				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				
				String linha = "";
				String retorno = "";
				
				while((linha = fr.readLine()) != null) {
					
					List<String> lista = List.of(linha.split(";"));
					
					if(lista.get(2).equals(CPF)) {
					
						Pessoa pessoa = new Pessoa();
						pessoa.setIdentificador(Integer.valueOf(lista.get(0)));
						pessoa.setNome(lista.get(1));
						pessoa.setCPF(lista.get(2));
						pessoa.setDataNascimento(LocalDate.parse(lista.get(3), dtf));
						
						return pessoa;	
						
					
					}
															
				}
				
				//retorno = "" -> não tem CPF			
				if(retorno.equals("")) {
					Pessoa pessoa = new Pessoa();
					pessoa.setIdentificador(-1);
					return pessoa;
				}
				else {
					return null;
				}
				
			} 
			catch (FileNotFoundException e) {
				//não tem dados no arquivo.
				Pessoa pessoa = new Pessoa();
				pessoa.setIdentificador(-2);
				return pessoa;

			}
			
			catch (IOException e) {
				Pessoa pessoa = new Pessoa();
				pessoa.setIdentificador(-3);
				return pessoa;
			}
							
		}	

		public String listaPessoasPorDataNascimento(String dataNasc) {		
			
			try {
				
				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				
				BufferedReader fr = new BufferedReader(new FileReader("./pessoas.txt", 
						StandardCharsets.UTF_8));
				
				String linha = "";
				String retorno = "";
				
				while((linha = fr.readLine()) != null) {
					
					List<String> lista = List.of(linha.split(";"));
					
					if(lista.get(3).equals(dataNasc)) {
					
						retorno += "    [ id: " + lista.get(0) + "; " +
								"nome: " + lista.get(1) + " CPF: " +
								new BibliotecaUtil().formataCPF(lista.get(2)) + " ; Nasc: " + 
								lista.get(3) + " ]\n";										
					
					}
															
				}
				//"" -> não tem data nasc
				return retorno;			
				
			} 
			catch (FileNotFoundException e) {
				//não tem dados no arquivo.
				return "-2";
			}
			
			catch (IOException e) {
				//Problemas Técnicos
				return "-1";
			}
				
		}
	}
