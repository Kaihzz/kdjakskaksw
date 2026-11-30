package Caiobostabrancalindo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CarroRepositorio {
		
	public void insereCarro(Carro carroP) {

		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter("./carros.txt", StandardCharsets.UTF_8, true));
	        String linha = carroP.getIdentificador() + ";" + carroP.getMarca() + ";" + carroP.getModelo() +
	        		";" + carroP.getCategoria() + ";" + carroP.isLocated();
	        writer.write(linha);
	        writer.newLine();
	        writer.flush();	
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 		
	}

	public void alteraBanco(Carro carroP) {

		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter("./carros.txt", StandardCharsets.UTF_8, false));
	        String linha = carroP.getIdentificador() + ";" + carroP.getMarca() + ";" + carroP.getModelo() +
	        		";" + carroP.getCategoria() + ";" + carroP.isLocated();
	        writer.write(linha);
	        writer.newLine();
	        writer.flush();	
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 		
	}	
	
	public int devolveProximoIdentificador() {

		try {	
			BufferedReader reader = new BufferedReader(
					new FileReader("./carros.txt", StandardCharsets.UTF_8));
			
			String linha = "";
			int proximoIdentificador = 1;
			
			while(linha != null) {
				
				linha = reader.readLine();
				
				if(linha != null) {
					
					List<String> dados = new ArrayList<>(List.of(linha.split(";")));				 		
					proximoIdentificador = Integer.parseInt(dados.get(0));
					
				}
				
			}
			
			return ++proximoIdentificador;
			
		} catch (FileNotFoundException e) {
		    //não existe nenhum arquivo no banco de dados. O retorno é 1
		    return 1;
		} catch (IOException e) {
			//Se o retorno é -1, algum problema aconteceu no momento da gravação
			return -1;
		} 
	}
	
	public String listaTodosCarros() {
		
		try {	
			BufferedReader reader = new BufferedReader(
					new FileReader("./carros.txt", StandardCharsets.UTF_8));			
			String linha = "";			
			String retorno = "";
			String situacao = "";
			List<List<String>> dados = new ArrayList<>();
			
			while(linha != null) {
				
				linha = reader.readLine();				
				
				if(linha != null) {										
					dados.add(new ArrayList<String>(List.of(linha.split(";"))));					
				}				
			}
			
			for(List<String> lista: dados) {
				
				if(Boolean.parseBoolean(lista.get(4))) {
					situacao = "locado";
				}
				else {
					situacao = "disponível";
				}
				
				retorno += "      [ identificador: " + 
						String.format("%04d", Integer.parseInt(lista.get(0))) + 
						" - marca: " + lista.get(1) + 
						" - modelo: " + lista.get(2) + 
						" - categoria: " + lista.get(3) + 
						" - situação: " + situacao + " ]\n";						
				
			}
			
			return retorno;
			
		} catch (FileNotFoundException e) {
		    //não existe nenhum registro no banco de dados
		    return "-1";
		} catch (IOException e) {
			//algum problema aconteceu
			return "-2";
		} 			
		
	}

	public String listaCarrosPorIdentificador(int identificadorP) {
		
		try {	
			BufferedReader reader = new BufferedReader(
					new FileReader("./carros.txt", StandardCharsets.UTF_8));			
			String linha = "";			
			String retorno = "";
			String situacao = "";
			List<List<String>> dados = new ArrayList<>();
			
			while(linha != null) {
				
				linha = reader.readLine();				
				
				if(linha != null) {										
					dados.add(new ArrayList<String>(List.of(linha.split(";"))));					
				}				
			}
			
			for (List<String> lista : dados) {

				if (Integer.parseInt(lista.get(0)) == identificadorP) {
					
					if (Boolean.parseBoolean(lista.get(4))) {
						situacao = "locado";
					} 
					else {
						situacao = "disponível";
					}

					retorno += "      [ identificador: " + 
							String.format("%04d", Integer.parseInt(lista.get(0))) + 
							" - marca: " + lista.get(1) + 
							" - modelo: " + lista.get(2) + 
							" - categoria: " + lista.get(3) + 
							" - situação: " + situacao + " ]\n";						

				}
			}
			
			if(retorno.equals("")) {
				//identificador não existe
				retorno = "-3";
			}
			
			return retorno;
			
		} catch (FileNotFoundException e) {
		    //não existe nenhum registro no banco de dados
		    return "-1";
		} catch (IOException e) {
			//algum problema aconteceu
			return "-2";
		} 			
		
	}
			
	public int alteraSituacaoCarro(int identificadorP, boolean situacaoP) {
		
		try {	
			BufferedReader reader = new BufferedReader(
					new FileReader("./carros.txt", StandardCharsets.UTF_8));
			
			Carro carro = new Carro();
			String linha = "";			
			String retorno = "";
			String situacao = "";
			boolean existeIdentificador = false;
			List<List<String>> dados = new ArrayList<>();
			
			while(linha != null) {
				
				linha = reader.readLine();				
				
				if(linha != null) {										
					dados.add(new ArrayList<String>(List.of(linha.split(";"))));					
				}				
			}
			
			for(List<String> lista: dados) {
				
				if(Integer.parseInt(lista.get(0)) == identificadorP) {
					
					if(Boolean.parseBoolean(lista.get(4)) != situacaoP) {
						lista.set(4, String.valueOf(situacaoP));
						existeIdentificador = true;
					}
					else {
						//carro já está locado ou já está disponível
						return -4;
					}
					
				}

			}

			if(existeIdentificador) {		
				int contador = 1;
				
				for(List<String> lista: dados) {					
					
					carro.setIdentificador(Integer.parseInt(lista.get(0)));
					carro.setMarca(lista.get(1));
					carro.setModelo(lista.get(2));
					carro.setCategoria(lista.get(3));
					carro.setLocated(Boolean.parseBoolean(lista.get(4)));
					
					if(contador == 1) {
						this.alteraBanco(carro);
						contador++;
					}
					else {
						this.insereCarro(carro);
					}																
				  
				}
				
				//a operação ocorreu com sucesso
				return 1;
			}
			else {
				//não existe identificador
				return -3;
			}
																
		} catch (FileNotFoundException e) {
		    //não existe nenhum registro no banco de dados
		    return -1;
		} catch (IOException e) {
			//algum problema aleatório aconteceu
			return -2;
		} 			
		
	}			
	
}