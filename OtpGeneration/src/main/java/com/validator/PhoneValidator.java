package com.validator;

import java.util.regex.Pattern;

public class PhoneValidator 
{
	private static final Pattern PATTERN=
	Pattern.compile("^\\+[1-9]\\d{9,14}$");
	
	public static void validate(String phone)
	{
		if(phone==null || phone.isBlank())
		{
			throw new RuntimeException("phone number is requerd");
		}
		if(!PATTERN.matcher(phone).matches())
		{
			throw new RuntimeException("invalid phoneNumber formate");
		}
	}

}
