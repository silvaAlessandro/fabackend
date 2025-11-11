package br.com.financas.entity;

public enum TipoReceitaDespesa {

	DESPESA(1l, "Despesa", "Lancamento oriundas despesas"), 
	RECEITA(2l, "Receita", "Lançamento oriundas de Receitas");

	TipoReceitaDespesa(Long id, String nome, String descricao) {
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
	}

	private Long id;
	private String nome;
	private String descricao;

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
	
	public static TipoReceitaDespesa getTipoReceitaDespesa(Long idTipoReceitaDespesa)
	{
		for(TipoReceitaDespesa tp: TipoReceitaDespesa.values())
		{
			if(tp.getId() == idTipoReceitaDespesa)
				return tp;
		}
		return null;
	}

}
