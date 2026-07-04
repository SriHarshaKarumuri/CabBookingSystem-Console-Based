package com.virtusa.cab.presentation;

import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.virtusa.cab.dao.CustomerDAO;
import com.virtusa.cab.validations.Validator;

public class CustomerCreate {
	
	private CustomerCreate() {
		
	}
	private static final Logger logger = LogManager.getLogger(CustomerCreate.class);
	
	@SuppressWarnings("resource")
	public static boolean createCustomer() {
		Scanner sc = new Scanner(System.in);
		logger.info(ConsoleColors.ANSI_GREEN+"Note:-");
		logger.info("1.Customer name should not be null and no special characters");
		logger.info("2.Customer email should contain @domain name.com");
		logger.info("3.Password pattern {Pass@_01} ");
		logger.info("4.Mobile number should start with 6,7,8,9"+ConsoleColors.ANSI_RESET);
		
		String mobno="";
		String pass="";
		String name="";
		String email="";
		boolean n = true;
		boolean e = true;
		boolean p = true;
		boolean m=true;
		
		do {
			logger.info(ConsoleColors.ANSI_GREEN+"Enter name"+ConsoleColors.ANSI_RESET);
			name = sc.next();
			if(!Validator.name(name)) {
				n=false;
			}
			else 
				logger.warn(ConsoleColors.ANSI_RED+"Wrong type of Name"+ConsoleColors.ANSI_RESET);
		}while(n);
		
		do {
			logger.info(ConsoleColors.ANSI_RESET+"Enter email"+ConsoleColors.ANSI_RESET);
			email = sc.next();
			if(Validator.mail(email))
				e=false;
			else 
				logger.warn(ConsoleColors.ANSI_RED+"Wrong type of Email Retype email"+ConsoleColors.ANSI_RESET);
		}while(e);
		
		do {
			logger.info(ConsoleColors.ANSI_GREEN+"Enter password"+ConsoleColors.ANSI_RESET);
			pass = sc.next();
			if(Validator.pwd(pass))
				p=false;
			else
				logger.warn(ConsoleColors.ANSI_RED+"Wrong type of Password Retype pass"+ConsoleColors.ANSI_RESET);
		}while(p);
		
		do {
			logger.info(ConsoleColors.ANSI_GREEN+"Enter mobno"+ConsoleColors.ANSI_RESET);
			mobno = sc.next();
			if(Validator.mobno(mobno) && mobno.length()==10) 
				m=false;
			else
				logger.warn(ConsoleColors.ANSI_RED+" |*| Wrong type of Mobile Number"+ConsoleColors.ANSI_RESET);
		}while(m);
		
		if(CustomerDAO.register(name,email,pass,mobno)) {
			logger.info(ConsoleColors.ANSI_GREEN+" |*| Customer Created Successfully"+ConsoleColors.ANSI_RESET);
			return true;
		}
		else
			logger.warn(ConsoleColors.ANSI_RED+" |*| Error Occured in Creating Customer Try Again"+ConsoleColors.ANSI_RESET);
		sc.close();
		return false;
	}
	
}
