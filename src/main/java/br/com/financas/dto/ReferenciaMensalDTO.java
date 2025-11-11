package br.com.financas.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import br.com.financas.entity.ReferenciaMensal;
import br.com.financas.entity.ReferenciaMensalItens;

public class ReferenciaMensalDTO {

	private Long id;

	private String mes;

	private Integer ano;

	private String descricao;

	private List<ReferenciaMensalItensDTO> itens;

	private String valorMensal;
	
	public ReferenciaMensalDTO() {

	}

	public ReferenciaMensalDTO(Long id, String mes, Integer ano, String descricao,
			List<ReferenciaMensalItensDTO> itens) {
		super();
		this.id = id;
		this.mes = mes;
		this.ano = ano;
		this.descricao = descricao;
		this.itens = itens;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return mes;
	}

	public void setNome(String nome) {
		this.mes = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public List<ReferenciaMensalItensDTO> getItens() {
		return itens;
	}

	public void setItens(List<ReferenciaMensalItensDTO> itens) {
		this.itens = itens;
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

	public String getValorMensal() {
		return valorMensal;
	}

	public void setValorMensal(String valorMensal) {
		this.valorMensal = valorMensal;
	}

	public static ReferenciaMensalDTO build(ReferenciaMensal ref) {
		ReferenciaMensalDTO dto = new ReferenciaMensalDTO();
		dto.setId(ref.getId());
		dto.setAno(ref.getAno());
		dto.setMes(ref.getMes());
		dto.setDescricao(ref.getDescricao());
		dto.setItens(buildListItens(ref.getItens()));
		BigDecimal vlr = new BigDecimal(0);
		for (ReferenciaMensalItens iten : ref.getItens()) {
			vlr.add(iten.getValor());
		}
		
		dto.setValorMensal(vlr.toString());
		return dto;
	}

	public static List<ReferenciaMensalItensDTO> buildListItens(List<ReferenciaMensalItens> lst) {
		List<ReferenciaMensalItensDTO> retorno = lst.stream().map(a -> {
			try {
				return new ReferenciaMensalItensDTO(a.getId(), a.getNome(), a.getReceitaDespesa(),
						a.getReceitaDespesa().getId(), a.getValor());
			} catch (Exception e) {
				e.printStackTrace();
			}
			return null;
		}).collect(Collectors.toList());

		return retorno;
	}

}
