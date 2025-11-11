package br.com.financas.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {
	
	private DateUtil()
	{
		
	}
	
	private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	
	public static Date stringToDate(String date) throws Exception
	{
		DateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");
		
		Date retorno;
		try 
		{
			retorno = fmt.parse(date);
			return retorno;
		}
		catch (ParseException e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage()); 
		}
	}
	
	public static String dateToString(Date dt) throws Exception
	{
		try
		{
			String retorno = sdf.format(dt);
			
			return retorno;			
		}
		catch(Exception e)
		{
			throw new Exception(e.getMessage());
		}
		
		
	}

}
