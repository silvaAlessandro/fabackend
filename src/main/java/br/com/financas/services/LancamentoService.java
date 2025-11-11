package br.com.financas.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import br.com.financas.config.messages.MessageResponse;
import br.com.financas.dto.LancamentoDTO;
import br.com.financas.entity.CartaoCredito;
import br.com.financas.entity.Lancamentos;
import br.com.financas.entity.TipoLancamento;
import br.com.financas.utils.DateUtil;
import br.com.financas.utils.FinancasUtils;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

@RequestScoped
public class LancamentoService {
	
	@Transactional
	public List<LancamentoDTO> getListAll() throws Exception
	{
		List<Lancamentos> lstLancamento = Lancamentos.listAll();
		List<LancamentoDTO> retorno = lstLancamento.stream()
				.map(a -> 
				{
					try 
					{
						return new LancamentoDTO(
								a.getId(),
								DateUtil.dateToString(a.getDtLancamento()),
								a.getTpLancamento().getId(),
								a.getVlrLancamento().toString(),
								a.getParcelado(),
								a.getDescricao(),
								a.getQtdParcelas(),
								a.getIsPgtoCartaoCredito(),
								a.getCartaoCredito().getId(),
								a.getCartaoCredito(),
								a.getTpLancamento());
					} 
					catch (Exception e) 
					{
						e.printStackTrace();
					}
					return null;
				}).collect(Collectors.toList()); 
		return retorno;
	}
	
	@Transactional
	public Lancamentos create(LancamentoDTO dto) throws Exception
	{
		try 
		{
			Lancamentos b = build(dto, Boolean.TRUE);
			b.persist();
			return b;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao inserir Lancamentos na base de dados" + e.getMessage());
		}
	}
	
	private Lancamentos build(LancamentoDTO dto, Boolean isCreate) throws Exception
	{
		Lancamentos b = new Lancamentos();
		
		if(!isCreate)
		{
			b.setId(b.getId());			
		}
		
		if(FinancasUtils.isNotNull(dto.getCartaoCreditoId()))
			b.setCartaoCredito(CartaoCredito.findById(dto.getCartaoCreditoId()));
			
		b.setDescricao(dto.getDescricao());
		b.setDtLancamento(DateUtil.stringToDate(dto.getDtLancamento()));
		b.setIsPgtoCartaoCredito(Boolean.TRUE);//TODO criar logica para pagamentos a vista
		b.setParcelado(Boolean.FALSE);//TODO criar logica para recuparar se valores são parcelados
		b.setQtdParcelas(1);
		b.setTpLancamento(TipoLancamento.findById(dto.getTpLancamento()));
		b.setVlrLancamento(FinancasUtils.convertStringtoBigDecimal(dto.getVlrLancamento()));
		return b;
	}
	
	@Transactional
	public MessageResponse update(LancamentoDTO dto) throws Exception
	{
		try 
		{
			Lancamentos b = Lancamentos.findById(dto.getId());
			build(dto, false);
			b.persistAndFlush();
			return new MessageResponse("Lancamentos alterado com sucesso", new Date());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao inserir Lancamentos na base de dados" + e.getMessage());
		}
	}
	
	
	@Transactional
	public MessageResponse delete(Long id) throws Exception
	{
		try 
		{
			Lancamentos b = Lancamentos.findById(id);
			b.delete();
			return new MessageResponse("Lancamentos deletado com sucesso.", new Date());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao deletar Lancamentos na base de dados" + e.getMessage());
		}
	}
	
	@Transactional
	public LancamentoDTO getByID(Long id) throws Exception
	{
		return LancamentoDTO.LancamentoBuild(Lancamentos.findById(id));
	}
}
