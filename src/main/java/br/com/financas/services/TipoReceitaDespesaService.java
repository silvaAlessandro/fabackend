package br.com.financas.services;

import java.util.ArrayList;
import java.util.List;

import br.com.financas.dto.TipoReceitaDespesaDTO;
import br.com.financas.entity.TipoReceitaDespesa;
import jakarta.enterprise.context.RequestScoped;

@RequestScoped
public class TipoReceitaDespesaService {
	
	public List<TipoReceitaDespesaDTO> listaTipoReceitaDespesa()
	{
		List<TipoReceitaDespesaDTO> retorno = new ArrayList<TipoReceitaDespesaDTO>();
		for(TipoReceitaDespesa tp : TipoReceitaDespesa.values())
		{
			TipoReceitaDespesaDTO dto = new TipoReceitaDespesaDTO();
			dto.setDescricao(tp.getDescricao());
			dto.setId(tp.getId());
			dto.setNome(tp.getNome());
			retorno.add(dto);
		}
		
		return retorno;
	}

}
