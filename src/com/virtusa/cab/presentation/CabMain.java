package com.virtusa.cab.presentation;

import java.util.Scanner;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class CabMain {
	
	public static final Logger logger = LogManager.getLogger(CabMain.class);
	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		logger.info(ConsoleColors.ANSI_GREEN+"\t\t\t\t\t------------------------ Welcome to Cab Booking System ----------------");
		logger.info("1.User\t2.Admin\t3.Driver");
		String ch = sc.next();
		if(ch.equals("2")) {
			logger.info("\n|*| Enter Your Registered Mail ID:");
			String gmail = sc.next();
			logger.info("Enter your password");
			String pass=sc.next();
			AdminMenu.adminMenu(gmail,pass);
		}
		else if(ch.equals("1")) {
			logger.info("\n|*| Enter Your Registered Mail ID:");
			String gmail = sc.next();
//			logger.info("Enter your password");
//			String pass=sc.next();
			CustomerMenu.customerMenu(gmail);
		}
		else if(ch.equals("3")) {
			logger.info("\n|*| Enter Your Registered Name:");
			String gmail = sc.next();
			logger.info("Enter your password");
			String pass=sc.next();
			DriverMenu.driverMenu(gmail,pass);
		}
		else {
			logger.info("Invalid Choice\t Relauch Program");
			System.exit(0);
		}	
		sc.close();

	}

}
