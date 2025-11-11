package br.com.financas.services;

import java.security.Principal;

import br.com.financas.dto.UsuarioDTO;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.SecurityContext;

public class UsuarioService {
	
	public Boolean login(UsuarioDTO dto, @Context SecurityContext sec)
	{
		
		Principal p = null;
		
		return false;
		
	}

}
