package br.com.financas.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import br.com.financas.config.messages.MessageResponse;
import br.com.financas.dto.BandeiraDTO;
import br.com.financas.entity.Bandeira;
import br.com.financas.utils.DateUtil;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

@RequestScoped
public class BandeiraService {
	
	@Transactional
	public List<BandeiraDTO> getListAll() throws Exception
	{
		List<Bandeira> lstBandeira = Bandeira.listAll();
		List<BandeiraDTO> retorno = lstBandeira.stream()
				.map(a -> 
				{
					try {
						return new BandeiraDTO(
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
	public Bandeira create(BandeiraDTO dto) throws Exception
	{
		try {
			Bandeira b = build(dto);
			b.persist();
			return b;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao inserir Bandeira na base de dados" + e.getMessage());
		}
	}
	
	private Bandeira build(BandeiraDTO dto) throws Exception
	{
		Bandeira b = new Bandeira();
		b.setId(b.getId());
		b.setDescricao(dto.getDescricao());
		b.setDtCriacao(DateUtil.stringToDate(dto.getDtCriacao()));
		b.setNome(dto.getNome());
		return b;
	}
	
	private Bandeira buildUpdate(BandeiraDTO dto, Bandeira b) throws Exception
	{
		b.setDescricao(dto.getDescricao());
		b.setDtCriacao(DateUtil.stringToDate(dto.getDtCriacao()));
		b.setNome(dto.getNome());
		return b;
	}
	
	@Transactional
	public MessageResponse update(BandeiraDTO dto) throws Exception
	{
		try {
			Bandeira b = Bandeira.findById(dto.getId());
			buildUpdate(dto, b);
			b.persistAndFlush();
			return new MessageResponse("Bandeira alterado com sucesso", new Date());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao inserir Bandeira na base de dados" + e.getMessage());
		}
	}
	
	
	@Transactional
	public MessageResponse delete(Long id) throws Exception
	{
		try 
		{
			Bandeira b = Bandeira.findById(id);
			b.delete();
			return new MessageResponse("Bandeira deletado com sucesso.", new Date());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new Exception("Error ao deletar Bandeira na base de dados" + e.getMessage());
		}
	}
	
	@Transactional
	public BandeiraDTO getByID(Long id) throws Exception
	{
		return BandeiraDTO.build(Bandeira.findById(id));
	}
}
