package br.com.financas.respository;


import java.util.List;

import br.com.financas.entity.Banco;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

@RequestScoped
public class BancoRepository extends PanacheEntityBase{
	
	@Transactional
	public void create(Banco banco){
		persist(banco);
		System.out.println("banco inserido com sucesso!");
	}
	
	@Transactional
	public List<Banco> findAllBanco()
	{
		return Banco.findAll().list();
	}
	
	@Transactional
	public void delete(Banco banco)
	{
		banco.delete();
	}

}
