package br.com.financas.entity;

import java.io.Serializable;
import java.util.List;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity(name = "referencia_mensal")
public class ReferenciaMensal extends PanacheEntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5958129243671650742L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(name = "mes")
	private String mes;

	@Column(name = "ano")
	private Integer ano;

	@Column(name = "descricao")
	private String descricao;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "referenciaMensal", orphanRemoval = true, fetch = FetchType.EAGER)
	private List<ReferenciaMensalItens> itens;

	public ReferenciaMensal(Long id, String mes, Integer ano, String descricao, List<ReferenciaMensalItens> itens) {
		super();
		this.id = id;
		this.mes = mes;
		this.ano = ano;
		this.descricao = descricao;
		this.itens = itens;
	}

	public ReferenciaMensal() {

	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public Integer getAno() {
		return ano;
	}

	public void setAno(Integer ano) {
		this.ano = ano;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public List<ReferenciaMensalItens> getItens() {
		return itens;
	}

	public void setItens(List<ReferenciaMensalItens> itens) {
		this.itens = itens;
	}

	@Override
	public String toString() {
		return "ReferenciaMensal [id=" + id + ", mes=" + mes + ", ano=" + ano + ", descricao=" + descricao + ", itens="
				+ itens + "]";
	}

}
