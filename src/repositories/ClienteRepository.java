package repositories;

import java.io.FileWriter;
import java.io.PrintWriter;

import entities.Cliente;

public class ClienteRepository {
	
	/*
	 * Metodo para receber os dados de um cliente
	 * e gravar em um arquivo de extensão TXT
	 * 
	 */
	
	public void exportar(Cliente cliente) {
		
		try {
			var fileWriter = new FileWriter("cliente.txt", true);
			var printWriter = new PrintWriter(fileWriter);
			printWriter.print("\n" + cliente.getId());
			printWriter.print("\n" + cliente.getNome());
			printWriter.print("\n" + cliente.getEmail());
			printWriter.print("\n" + cliente.getCadastradoEm());
			printWriter.println("\n------------------------------");
			
			printWriter.close();
			
			System.out.println("\nDados gravados com sucesso!");
			
			
		}
		catch(Exception e){//capturar a exceção(FALHA)
			
			System.out.println("\nErro" +e.getMessage());
			
		}
		
	}

}
