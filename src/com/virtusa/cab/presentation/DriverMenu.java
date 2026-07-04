package com.virtusa.cab.presentation;

import java.util.List;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.virtusa.cab.dao.DriverDAO;
import com.virtusa.cab.dto.Drivers;
import com.virtusa.cab.validations.Validator;

public class DriverMenu {
	
	private DriverMenu() {
		
	}
	
	private static final Logger logger = LogManager.getLogger(DriverMenu.class);
	
	public static void driverMenu(String gmail,String pass) {
		Scanner sc = new Scanner(System.in);
		List<Drivers> arrli = DriverDAO.validateLogin(gmail, pass);
		if(arrli.isEmpty()) {
			logger.info(ConsoleColors.ANSI_RED+"No Account Found with Credentials"+ConsoleColors.ANSI_RESET);
			System.exit(0);
		}
		int ch=0;
		do {
			logger.info(ConsoleColors.ANSI_GREEN+"1.Update Info\t2.View Bookings\t3.End Trip\t4.LogOut"+ConsoleColors.ANSI_RESET);
			String inp = sc.next();
			if(inp.equals("1")) {
				boolean e=true;
				String name="";
				String passe="";
				boolean p =true;
				do {
					logger.info(ConsoleColors.ANSI_RESET+"Enter Name"+ConsoleColors.ANSI_RESET);
					name = sc.next();
					if(!Validator.name(name))
						e=false;
					else 
						logger.warn(ConsoleColors.ANSI_RED+"Invalid Format"+ConsoleColors.ANSI_RESET);
				}while(e);
				do {
					logger.info(ConsoleColors.ANSI_GREEN+"Enter password"+ConsoleColors.ANSI_RESET);
					passe = sc.next();
					if(Validator.pwd(passe))
						p=false;
					else
						logger.warn(ConsoleColors.ANSI_RED+"Wrong type of Password Retype pass"+ConsoleColors.ANSI_RESET);
				}while(p);
				if(DriverDAO.updateInfo(name,passe,arrli.get(0).getDid())) {
					logger.info("Updated Success   ---Login Again");
					System.exit(0);
				}
				ch=1;
				
			}
			else if(inp.equals("2")) {
				if(!DriverDAO.viewBooking(arrli.get(0).getDid()))
					Displayer.nobookings();
				ch=1;
			}
			else if(inp.equals("3")) {
				if(DriverDAO.endTrip(arrli.get(0).getDid()))
					logger.info("Trip Ended");
				else
					logger.info("Your are having no trips to end");
				ch=1;
			}
			else
			{
				logger.info("ThankYou");
				System.exit(0);
			}
		}
		while(ch==1);
		
		
	}

}
