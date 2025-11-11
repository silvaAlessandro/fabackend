package br.com.financas.dto;

import br.com.financas.entity.Bandeira;
import br.com.financas.utils.DateUtil;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class BandeiraDTO extends DefaultDTO {

	public BandeiraDTO(String nome, String descricao, String dtCriacao) {
		super(nome, descricao, dtCriacao);
		
	}
	public BandeiraDTO(Long id, String nome, String descricao, String dtCriacao) {
		super(id, nome, descricao, dtCriacao);
	}

	public BandeiraDTO() {
	}

	public static BandeiraDTO build(Bandeira Bandeira) throws Exception {
		BandeiraDTO dto = new BandeiraDTO();
		dto.setDescricao(Bandeira.getDescricao());
		dto.setId(Bandeira.getId());
		dto.setNome(Bandeira.getNome());
		dto.setDtCriacao(DateUtil.dateToString(Bandeira.getDtCriacao()));
		return dto;
	}

}
