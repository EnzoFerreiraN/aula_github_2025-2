import java.util.Scanner;

public class Cliente {
	private String nome;
	private String cpf;
	private String telefone;
	private String email;

	public Cliente(String nome, String cpf, String telefone, String email) {
		this.nome = nome;
		this.cpf = cpf;
		this.telefone = telefone;
		this.email = email;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Cliente{" +
				"nome='" + nome + '\'' +
				", cpf='" + cpf + '\'' +
				", telefone='" + telefone + '\'' +
				", email='" + email + '\'' +
				'}';
	}

	public static Cliente cadastrarCliente() {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("\n=== Cadastro de Cliente ===");
		
		System.out.print("Nome: ");
		String nome = scanner.nextLine();
		
		System.out.print("CPF: ");
		String cpf = scanner.nextLine();
		
		System.out.print("Telefone: ");
		String telefone = scanner.nextLine();
		
		System.out.print("Email: ");
		String email = scanner.nextLine();
		
		scanner.close();
		
		return new Cliente(nome, cpf, telefone, email);
	}
}
