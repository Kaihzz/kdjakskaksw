package trabalho002;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PessoaLogica {

	PessoaRepositorio repositorio = new PessoaRepositorio();
	BibliotecaUtil biblioteca = new BibliotecaUtil();

	public int inserePessoa(Pessoa pessoa) {

		if (!biblioteca.isCPF(pessoa.getCPF())) {
			return -2;
		}

		Pessoa pessoaEncontrada = repositorio.listaPessoasPorCPF1(pessoa.getCPF());

		if (pessoaEncontrada.getIdentificador() > 0) {
			return -3;
		}

		if (pessoaEncontrada.getIdentificador() == -3) {
			return -1;
		}

		return repositorio.inserePessoa(pessoa, true);
	}

	public int devolveProximoIdentificador() {

		return repositorio.devolveProximoIdentificador();
	}

	public String listaPessoas() {

		return repositorio.listaPessoas();
	}

	public String listaPessoasPorCPF(String CPF) {

		return repositorio.listaPessoasPorCPF(CPF);
	}

	public LocalDate buscaPessoaPorCPF(String CPF, Pessoa pessoa) {

		Pessoa retorno = repositorio.listaPessoasPorCPF1(CPF);

		pessoa.setIdentificador(retorno.getIdentificador());

		if (retorno.getIdentificador() > 0) {
			pessoa.setNome(retorno.getNome());
			pessoa.setCPF(retorno.getCPF());
			pessoa.setDataNascimento(retorno.getDataNascimento());
		}

		return retorno.getDataNascimento();
	}

	public Pessoa listaPessoaPorCPF1(String CPF) {

		return repositorio.listaPessoasPorCPF1(CPF);
	}

	public String listaPessoasPorDataNasc(LocalDate data) {

		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		return repositorio.listaPessoasPorDataNascimento(
				data.format(dtf));
	}

	public int alteraPessoa(Pessoa pessoa) {

		return repositorio.alteraPessoa(pessoa);
	}

	public int excluiPessoa(Pessoa pessoa) {

		return repositorio.excluiPessoa(pessoa);
	}
}