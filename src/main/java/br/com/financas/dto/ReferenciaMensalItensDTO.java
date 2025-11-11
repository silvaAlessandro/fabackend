package br.com.financas.dto;

import java.math.BigDecimal;

import br.com.financas.entity.TipoReceitaDespesa;

public class ReferenciaMensalItensDTO {

	private Long id;
	private String nome;
	private TipoReceitaDespesa receitaDespesa;
	private Long tipoReceitaDespesaId;
	private BigDecimal valor;
	
	

	public ReferenciaMensalItensDTO() {

	}

	public ReferenciaMensalItensDTO(Long id, String nome, TipoReceitaDespesa receitaDespesa, Long tipoReceitaDespesaId,
			BigDecimal valor) {
		super();
		this.id = id;
		this.nome = nome;
		this.receitaDespesa = receitaDespesa;
		this.tipoReceitaDespesaId = tipoReceitaDespesaId;
		this.valor = valor;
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

	public TipoReceitaDespesa getReceitaDespesa() {
		return receitaDespesa;
	}

	public void setReceitaDespesa(TipoReceitaDespesa receitaDespesa) {
		this.receitaDespesa = receitaDespesa;
	}

	public Long getTipoReceitaDespesaId() {
		return tipoReceitaDespesaId;
	}

	public void setTipoReceitaDespesaId(Long tipoReceitaDespesaId) {
		this.tipoReceitaDespesaId = tipoReceitaDespesaId;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

}
