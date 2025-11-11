package br.com.financas.services;

import br.com.financas.respository.LoginRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;

@RequestScoped
public class LoginService {
	
	@Inject
	private LoginRepository repo;
	
}
