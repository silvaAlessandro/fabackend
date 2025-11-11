package br.com.financas.resources;

import br.com.financas.services.LoginService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/financas")
public class FinancasResource {
	
	@Inject
	private LoginService service;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {
        try {
        	System.out.println("metodo inicial");
			return "Login criado com sucesso - ";
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
        finally {
        	System.out.println("teste");
        }
    }
}