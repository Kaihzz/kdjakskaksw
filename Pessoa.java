	package trabalho002;

	import java.time.LocalDate;

	public class Pessoa {

		private int identificador;
		private String nome;
		private String CPF;
		private LocalDate dataNascimento;

		public int getIdentificador() {
			return identificador;
		}

		public void setIdentificador(int identificador) {
			this.identificador = identificador;
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public String getCPF() {
			return CPF;
		}

		public void setCPF(String CPF) {
			this.CPF = CPF;
		}

		public LocalDate getDataNascimento() {
			return dataNascimento;
		}

		public void setDataNascimento(LocalDate dataNascimento) {
			this.dataNascimento = dataNascimento;
		}
	}
