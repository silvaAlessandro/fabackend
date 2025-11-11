package br.com.financas.config;

import jakarta.annotation.Priority;

@Priority(value = 100)
public class AuthenticationSecurityContextFilter {

	public static final String AUTHENTICATION_HEADER = "Authorization";

	/*
	 * @Override public void filter(ContainerRequestContext requestContext) throws
	 * IOException { String authHeaderVal =
	 * requestContext.getHeaderString(AUTHENTICATION_HEADER);
	 * 
	 * String subject = validBearerAuthorization(authHeaderVal, requestContext);
	 * if(subject == null) { Subject sb; }
	 * 
	 * }
	 * 
	 * 
	 * //TODO terminar a implementacao private String
	 * validBearerAuthorization(String header, ContainerRequestContext
	 * requestContext) { //consume JWT i.e. execute signature validation
	 * 
	 * 
	 * if(header.startsWith("Bearer")){
	 * 
	 * try {
	 * 
	 * //validate(header.split(" ")[1]);
	 * System.out.println("criar maneira de validacao do bearer");
	 * 
	 * } catch (InvalidJwtException ex) {
	 * 
	 * requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build(
	 * ));
	 * 
	 * } }else{
	 * 
	 * requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build(
	 * ));
	 * 
	 * }
	 * 
	 * return "123"; }
	 */
}
