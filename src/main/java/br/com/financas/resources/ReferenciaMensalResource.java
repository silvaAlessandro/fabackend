package br.com.financas.resources;

import br.com.financas.dto.ReferenciaMensalDTO;
import br.com.financas.entity.ReferenciaMensal;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/api/referenciaMensal")
@RequestScoped
public class ReferenciaMensalResource extends BaseResource<ReferenciaMensal> {

	@GET
	public Response getAllList() throws Exception {
		try {
			return Response.status(Response.Status.OK).entity(referencialMensalService.getListAll()).build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

	@GET
	@Path("/findByID")
	public Response getLancamentoByID(@QueryParam("id") Long id) throws Exception {
		try {
			return Response.status(Response.Status.OK).entity(referencialMensalService.getByID(id)).build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

	@POST
	public Response create(ReferenciaMensalDTO referenciaMensalDTO) throws Exception {
		try {
			return Response.status(Response.Status.CREATED).entity(referencialMensalService.create(referenciaMensalDTO))
					.build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

	@PUT
	public Response update(ReferenciaMensalDTO referenciaMensalDTO) throws Exception {
		try {
			return Response.status(Response.Status.OK).entity(referencialMensalService.update(referenciaMensalDTO))
					.build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

	@DELETE
	public Response delete(@QueryParam("id") Long id) throws Exception {
		try {
			return Response.ok(referencialMensalService.delete(id)).build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

}
