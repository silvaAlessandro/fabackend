package br.com.financas.dto;

import br.com.financas.entity.TipoLancamento;
import br.com.financas.utils.DateUtil;

public class TipoLancamentoDTO extends DefaultDTO {

	public TipoLancamentoDTO() {
		
	}

	public TipoLancamentoDTO(Long id, String nome, String descricao, String dtCriacao) {
		super(id, nome, descricao, dtCriacao);
	}

	public TipoLancamentoDTO(String nome, String descricao, String dtCriacao) {
		super(nome, descricao, dtCriacao);
	}
	
	
	public static TipoLancamentoDTO build(TipoLancamento tpLancamento) throws Exception {
		TipoLancamentoDTO dto = new TipoLancamentoDTO();
		dto.setDescricao(tpLancamento.getDescricao());
		dto.setId(tpLancamento.getId());
		dto.setNome(tpLancamento.getNome());
		dto.setDtCriacao(DateUtil.dateToString(tpLancamento.getDtCriacao()));
		return dto;
	}

}
