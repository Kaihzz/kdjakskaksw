package Caiobostabrancalindo;

public class CarroLogica {

	private CarroRepositorio repositorio = new CarroRepositorio();

	public void insereCarro(Carro carroP) {
		repositorio.insereCarro(carroP);
	}

	public int devolveProximoIdentificador() {
		return repositorio.devolveProximoIdentificador();
	}

	public String listaTodosCarros() {
		return repositorio.listaTodosCarros();
	}

	public String listaCarrosPorIdentificador(int identificadorP) {
		return repositorio.listaCarrosPorIdentificador(identificadorP);
	}

	public int alteraSituacaoCarro(int identificadorP, boolean situacaoP) {
		return repositorio.alteraSituacaoCarro(identificadorP, situacaoP);
	}

}