package com.cjc.app;


import java.util.Base64;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;


@SpringBootApplication
public class Application {

	public static void main(String[] args)
	{
		SpringApplication.run(Application.class, args);
		
		// Creating JWT Token :
		
		String key = "cjcadmin";
		
	    String token = Jwts.builder()
		                   .setId("CJC10")
		                   .setSubject("JOHN")
		                   .setIssuer("CJC")
		                   .setIssuedAt(new Date(System.currentTimeMillis()))
		                   .setExpiration(new Date(System.currentTimeMillis()+TimeUnit.MINUTES.toMillis(5)))
		                   .signWith(SignatureAlgorithm.HS256, Base64.getEncoder().encode(key.getBytes()))
		                   .compact();
	    
	    System.out.println(token);
		
		 // String token = "eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiJDSkMxMCIsInN1YiI6IkpPSE4iLCJpc3MiOiJDSkMiLCJpYXQiOjE3NzA5MDc3MTcsImV4cCI6MTc3MDkwODAxN30.LMu3aQnL9Mgyv0kRrL78X2DE70N1HpV-EHRUGUmziPE";
	     
	     Claims claims = Jwts.parser()
	                         .setSigningKey(Base64.getEncoder().encode(key.getBytes()))
	                         .parseClaimsJws(token)
	                         .getBody();
	     
	     System.out.println(claims.getId());
	     System.out.println(claims.getSubject());
	     System.out.println(claims.getIssuer());
	     System.out.println(claims.getIssuedAt());
	     System.out.println(claims.getExpiration());
	} 
}
