package com.validator;

import java.util.regex.Pattern;

public class OtpValidator 
{
	private static final Pattern PATTERN=
			Pattern.compile("^\\d{6}$");
	
	public static void validate(String otp)
	{
		if(otp==null||otp.isBlank())
		{
			throw new RuntimeException("Otp is Required");
		}
		if(!PATTERN.matcher(otp).matches())
		{
			throw new RuntimeException("Otp Must Be 6 Digit");
		}
	}
			

}
