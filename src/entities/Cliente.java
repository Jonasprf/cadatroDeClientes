package entities;

import java.time.LocalDateTime;
import java.util.UUID;

public class Cliente {
	
	private UUID id;
	private String nome;
	private String email;
	private LocalDateTime cadastradoEm;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDateTime getCadastradoEm() {
		return cadastradoEm;
	}

	public void setCadastradoEm(LocalDateTime cadastradoEm) {
		this.cadastradoEm = cadastradoEm;
	}

}
