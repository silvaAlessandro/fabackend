package br.com.financas.security;

import java.security.Principal;
import java.util.Arrays;
import java.util.HashSet;

import org.eclipse.microprofile.jwt.Claims;
import org.eclipse.microprofile.jwt.JsonWebToken;

import io.smallrye.jwt.algorithm.ContentEncryptionAlgorithm;
import io.smallrye.jwt.algorithm.KeyEncryptionAlgorithm;
import io.smallrye.jwt.build.Jwt;
import jakarta.inject.Inject;

public class GenerateToken {

	@Inject
	JsonWebToken jwt;
	
	@Inject
	Principal p;

	/**
	 * Generate JWT token
	 */
	private String generateToken() {
		Long expireToken = System.currentTimeMillis() + 3600;
		String token = 
				Jwt.issuer("financas")
				.subject("financas")
				.groups(new HashSet<>(Arrays.asList("User", "Admin")))
				.expiresAt(expireToken)
				.sign();
		return token;
	}

	public String createEncriptJWT(Principal p) {
		String retorno = Jwt.subject(p.getName()).jwe().keyAlgorithm(KeyEncryptionAlgorithm.RSA_OAEP_256)
				.contentAlgorithm(ContentEncryptionAlgorithm.A256CBC_HS512).encrypt();
		return retorno;
	}
	
	public static void main(String[] args) 
	{
		System.out.println(new GenerateToken().generateToken());
	}
		
	
}
