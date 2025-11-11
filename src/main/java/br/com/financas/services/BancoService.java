package br.com.financas.services;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import br.com.financas.config.messages.MessageResponse;
import br.com.financas.dto.BancoDTO;
import br.com.financas.entity.Banco;
import br.com.financas.utils.DateUtil;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

@RequestScoped
public class BancoService {
	
	@Transactional
	public List<BancoDTO> getListAll() throws Exception
	{
		List<Banco> lstBanco = Banco.listAll();
		List<BancoDTO> retorno = lstBanco.stream()
				.map(a -> 
				{
					try {
						return new BancoDTO(
								a.getId(), 
								a.getNome(), 
								a.getDescricao(), 
								DateUtil.dateToString(a.getDtCriacao()),
								a.getLimiteChequeEspecial().toString(),
								a.getSaldo().toString());
					} catch (Exception e) {
						e.printStackTrace();
					}
					return null;
				}).collect(Collectors.toList()); 
		return retorno;
	}
	
	@Transactional
	public Banco createBanco(BancoDTO dto) throws Exception
	{
		try {
			Banco b = build(dto);
			b.persist();
			System.out.println(b);
			return b;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao inserir banco na base de dados" + e.getMessage());
		}
	}
	
	private Banco build(BancoDTO dto) throws Exception
	{
		Banco b = new Banco();
		b.setDescricao(dto.getDescricao());
		b.setDtCriacao(DateUtil.stringToDate(dto.getDtCriacao()));
		b.setLimiteChequeEspecial(new BigDecimal(dto.getLimiteChequeEspecial().replace(',', '.')));
		b.setSaldo(new BigDecimal(dto.getSaldo().replace(',', '.')));
		b.setNome(dto.getNome());
		return b;
	}
	
	private Banco buildUpdate(BancoDTO dto, Banco b) throws Exception
	{
		b.setDescricao(dto.getDescricao());
		b.setDtCriacao(DateUtil.stringToDate(dto.getDtCriacao()));
		b.setLimiteChequeEspecial(new BigDecimal(dto.getLimiteChequeEspecial().replace(',', '.')));
		b.setSaldo(new BigDecimal(dto.getSaldo().replace(',', '.')));
		b.setNome(dto.getNome());
		return b;
	}
	
	@Transactional
	public MessageResponse update(BancoDTO dto) throws Exception
	{
		try {
			Banco b = Banco.findById(dto.getId());
			buildUpdate(dto, b);
			b.persistAndFlush();
			return new MessageResponse("Banco alterado com sucesso", new Date());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao inserir banco na base de dados" + e.getMessage());
		}
	}
	
	
	@Transactional
	public MessageResponse delete(Long id) throws Exception
	{
		try 
		{
			Banco b = Banco.findById(id);
			b.delete();
			return new MessageResponse("Banco deletado com sucesso.", new Date());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao deletar banco na base de dados" + e.getMessage());
		}
	}
	
	@Transactional
	public BancoDTO getByID(Long id) throws Exception
	{
		return BancoDTO.build(Banco.findById(id));
	}
}
