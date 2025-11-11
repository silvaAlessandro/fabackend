package br.com.financas.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity(name = "referencia_mensal_itens")
public class ReferenciaMensalItens extends PanacheEntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@JsonbTransient
	@ManyToOne
	@JoinColumn(name = "id_referencia_mensal")
	private ReferenciaMensal referenciaMensal;

	@Column(name = "nome")
	private String nome;

	@Enumerated(EnumType.STRING)
	@Column(name = "receitadespesa")
	private TipoReceitaDespesa receitaDespesa;

	@Column(name = "valor")
	private BigDecimal valor;
	
	public ReferenciaMensalItens() {

	}

	public ReferenciaMensalItens(Long id, ReferenciaMensal referenciaMensal, String nome,
			TipoReceitaDespesa receitaDespesa, BigDecimal valor) {
		super();
		this.id = id;
		this.referenciaMensal = referenciaMensal;
		this.nome = nome;
		this.receitaDespesa = receitaDespesa;
		this.valor = valor;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ReferenciaMensal getReferenciaMensal() {
		return referenciaMensal;
	}

	public void setReferenciaMensal(ReferenciaMensal referenciaMensal) {
		this.referenciaMensal = referenciaMensal;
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

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	@Override
	public String toString() {
		return "ReferenciaMensalItens [id=" + id + ", referenciaMensal=" + referenciaMensal + ", nome=" + nome
				+ ", receitaDespesa=" + receitaDespesa + ", valor=" + valor + "]";
	}

}
