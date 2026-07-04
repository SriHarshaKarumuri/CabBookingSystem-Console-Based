package com.virtusa.cab.presentation;

import java.util.Scanner;

import org.apache.logging.log4j.*;

import com.virtusa.cab.dao.AdminDAO;

public class AdminMenu {
	
	private static final Logger logger = LogManager.getLogger(AdminMenu.class);
	
	private AdminMenu() {
		
	}
	
	
	public static void adminMenu(String gmail,String pass) {
		Scanner sc = new Scanner(System.in);
		if(!AdminDAO.validateLogin(gmail,pass)) {
			logger.info(ConsoleColors.ANSI_RED+"Invalid Credentials for "+gmail+ConsoleColors.ANSI_RESET);
			System.exit(0);
		}
			int cmd = 0;
		do {
			logger.info(ConsoleColors.ANSI_GREEN+"1.Customers\t2.Bookings\t3.Cabs\t4.Drivers\t5.Cities\t6.LogOut"+ConsoleColors.ANSI_RESET);
			int ch = sc.nextInt();
			if(ch==1) {
				AdminMenuExt.customerMenu();
				cmd=1;
			}
			else if(ch==2) {
				AdminMenuExt.bookingMenu();
				cmd=1;
			}
			else if(ch==3) {
				AdminMenuExt.cabMenu();
				cmd=1;
			}
			else if(ch==4) {
				AdminMenuExt.driverMenu();
				cmd=1;
			}
			else if(ch==5) {
				AdminMenuExt.cityMenu();
				cmd=1;
			}
			else {
				logger.info(ConsoleColors.ANSI_PURPLE+"ThankYou !!!");
				sc.close();
				System.exit(0);
			}
				
		} while(cmd==1);
		
	}
	
}
