package com.virtusa.cab.validations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {
	
	private Validator() {
		
	}
	
	public static boolean name(String name) {
		Pattern p = Pattern.compile("[^a-z ]",Pattern.CASE_INSENSITIVE);
		Matcher m = p.matcher(name);
		boolean regex=m.find();
		return regex;
	}
	
	public static boolean pwd(String s)
	{
		boolean regex=Pattern.matches("^(?=.*[0-9])"+ "(?=.*[a-z])(?=.*[A-Z])"+ "(?=.*[@#$%^!&+=])"+ "(?=\\S+$).{8,20}$", s);
		
		return regex;
	}
	public static boolean mail(String s)
	{
		boolean regex=Pattern.matches("^(?=.{1,64}@)[A-Za-z0-9-]+(\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$", s);
		
		return regex;
	}
	public static boolean mobno(String s)
	{
		boolean regex=Pattern.matches("(0|91)?[6-9][0-9]{9}", s) ;
		
		return regex;
	}

}
