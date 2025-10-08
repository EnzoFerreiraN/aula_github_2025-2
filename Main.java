import java.util.ArrayList;
import java.util.Arrays;

public class Main {
	private static ArrayList<Cliente> clientes = new ArrayList<>();

	public static void main(String[] args) {
		boolean continuar = true;
		
		while (continuar) {
			Menu mainMenu = new Menu("Menu Principal", Arrays.asList("Conta", "Cliente", "Operacoes", "Sair"));
			int opcao = mainMenu.getSelection();
			
			switch (opcao) {
				case 1:
					System.out.println("\nOpcao 'Conta' foi selecionada");
					// Adicione aqui a funcionalidade de Conta
					break;
				case 2:
					menuCliente();
					break;
				case 3:
					System.out.println("\nOpcao 'Operacoes' foi selecionada");
					// Adicione aqui a funcionalidade de Operacoes
					break;
				case 4:
					continuar = false;
					System.out.println("\nEncerrando o sistema...");
					break;
			}
		}
		
		System.out.println("Fim");
	}

	private static void menuCliente() {
		Menu clienteMenu = new Menu("Menu Cliente", Arrays.asList("Cadastrar Cliente", "Listar Clientes", "Voltar"));
		int opcao = clienteMenu.getSelection();
		
		switch (opcao) {
			case 1:
				Cliente novoCliente = Cliente.cadastrarCliente();
				clientes.add(novoCliente);
				break;
			case 2:
				listarClientes();
				break;
			case 3:
				// Voltar ao menu principal
				break;
		}
	}

	private static void listarClientes() {
		System.out.println("\n=== Lista de Clientes ===");
		if (clientes.isEmpty()) {
			System.out.println("Nenhum cliente cadastrado.");
		} else {
			for (int i = 0; i < clientes.size(); i++) {
				System.out.println((i + 1) + ". " + clientes.get(i));
			}
		}
		System.out.println();
	}
}