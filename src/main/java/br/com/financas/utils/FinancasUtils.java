package br.com.financas.utils;

import java.math.BigDecimal;

public class FinancasUtils {
	
	private FinancasUtils() 
	{
		
	}
	
	public static Boolean isNotNull(Object obj)
	{
		if(obj != "" || obj != null)
			return true;
		
		return false;
	}
	
	/**
	 * 
	 * @param str
	 * @return
	 */
	public static BigDecimal convertStringtoBigDecimal(String str)
	{
		if(isNotNull(str)) 
		{
			return new BigDecimal(str.replace(',', '.'));
		}
		
		return new BigDecimal("0");
	}

}
