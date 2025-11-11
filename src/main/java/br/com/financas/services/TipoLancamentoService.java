package br.com.financas.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import br.com.financas.config.messages.MessageResponse;
import br.com.financas.dto.TipoLancamentoDTO;
import br.com.financas.entity.TipoLancamento;
import br.com.financas.utils.DateUtil;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

@RequestScoped
public class TipoLancamentoService {
	
	@Transactional
	public List<TipoLancamentoDTO> getListAll() throws Exception
	{
		List<TipoLancamento> lstTipoLancamento = TipoLancamento.listAll();
		List<TipoLancamentoDTO> retorno = lstTipoLancamento.stream()
				.map(a -> 
				{
					try {
						return new TipoLancamentoDTO(
								a.getId(),
								a.getNome(), 
								a.getDescricao(), 
								DateUtil.dateToString(a.getDtCriacao()));
					} catch (Exception e) {
						e.printStackTrace();
					}
					return null;
				}).collect(Collectors.toList()); 
		return retorno;
	}
	
	@Transactional
	public TipoLancamento create(TipoLancamentoDTO dto) throws Exception
	{
		try {
			TipoLancamento b = build(dto);
			b.persist();;
			return b;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao inserir TipoLancamento na base de dados" + e.getMessage());
		}
	}
	
	private TipoLancamento build(TipoLancamentoDTO dto) throws Exception
	{
		TipoLancamento b = new TipoLancamento();
		b.setId(b.getId());
		b.setDescricao(dto.getDescricao());
		b.setDtCriacao(DateUtil.stringToDate(dto.getDtCriacao()));
		b.setNome(dto.getNome());
		return b;
	}
	
	private TipoLancamento buildUpdate(TipoLancamentoDTO dto, TipoLancamento b) throws Exception
	{
		b.setDescricao(dto.getDescricao());
		b.setDtCriacao(DateUtil.stringToDate(dto.getDtCriacao()));
		b.setNome(dto.getNome());
		return b;
	}
	
	@Transactional
	public MessageResponse update(TipoLancamentoDTO dto) throws Exception
	{
		try {
			TipoLancamento b = TipoLancamento.findById(dto.getId());
			buildUpdate(dto, b);
			b.persistAndFlush();
			return new MessageResponse("TipoLancamento alterado com sucesso", new Date());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao inserir TipoLancamento na base de dados" + e.getMessage());
		}
	}
	
	
	@Transactional
	public MessageResponse delete(Long id) throws Exception
	{
		try 
		{
			TipoLancamento b = TipoLancamento.findById(id);
			b.delete();
			return new MessageResponse("TipoLancamento deletado com sucesso.", new Date());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao deletar TipoLancamento na base de dados" + e.getMessage());
		}
	}
	
	@Transactional
	public TipoLancamentoDTO getByID(Long id) throws Exception
	{
		return TipoLancamentoDTO.build(TipoLancamento.findById(id));
	}

}
