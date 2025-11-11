package br.com.financas.respository;

import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

@RequestScoped
public class LoginRepository{
	
	@Transactional
	public void create(){
		System.out.println("metodo create login repository");
		
	}

}
