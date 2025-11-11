package br.com.financas.dto;

public class DefaultDTO {

	private Long id;
	private String nome;
	private String descricao;
	private String dtCriacao;

	public DefaultDTO() {
	}

	public DefaultDTO(Long id, String nome, String descricao, String dtCriacao) {
		super();
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.dtCriacao = dtCriacao;
	}

	public DefaultDTO(String nome, String descricao, String dtCriacao) {
		super();
		this.nome = nome;
		this.descricao = descricao;
		this.dtCriacao = dtCriacao;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getDtCriacao() {
		return dtCriacao;
	}

	public void setDtCriacao(String dtCriacao) {
		this.dtCriacao = dtCriacao;
	}

	@Override
	public String toString() {
		return "DefaultDTO [id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", dtCriacao=" + dtCriacao
				+ "]";
	}

}
