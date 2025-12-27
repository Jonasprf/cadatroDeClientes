package principal;

import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.UUID;

import entities.Cliente;
import repositories.ClienteRepository;

public class Main {

	public static void main(String[] args) {
		
		System.out.println("\nProjeto de cadastro de clientes.\n");
		
		var cliente = new Cliente();
		
		cliente.setId(UUID.randomUUID());
		//gerando um ID aleatório
		
		cliente.setCadastradoEm(LocalDateTime.now());
		//gerando data e hora atual
		
		//criando um objeto da classe Scanner
		var scanner = new Scanner(System.in);
		
		//capturando o nme do cliente informado pelo usuário
		System.out.print("Informe o nome do cliente....:");
		cliente.setNome(scanner.nextLine());
		
		//capturando o email do cliente informado pelo usuário
		System.out.print("Informe o email do cliente...:");
		cliente.setEmail(scanner.nextLine());
		
		//imprimindo os dados do cliente
		System.out.println("\nDados do cliente");
		System.out.println("id.........."+ cliente.getId());
		System.out.println("Nome........." + cliente.getNome()); 
		System.out.println("Email........" + cliente.getEmail());
		System.out.println("Cadastro em:" + cliente.getCadastradoEm());
		
		//criando um objeto da classe repositorio
		var clienteRepository = new ClienteRepository();
		//exportar o arquivo do cliente para arquivovp
		clienteRepository.exportar(cliente);
		
		scanner.close();
	}
	

}
