package br.com.financas.security;

import java.security.Principal;

public class Role implements Principal {

	private String name;

	public void setName(String name) {
		this.name = name;
	}

	public Role(String name) {
		super();
		this.name = name;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}

}
