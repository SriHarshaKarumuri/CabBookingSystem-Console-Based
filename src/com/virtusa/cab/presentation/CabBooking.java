package com.virtusa.cab.presentation;

import java.util.List;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.virtusa.cab.dao.CustomerDAO;
import com.virtusa.cab.dao.DriverDAO;
import com.virtusa.cab.dto.Customer;

public class CabBooking {
	
	private CabBooking() {
		
	}
	
	private static final Logger logger = LogManager.getLogger(CabBooking.class);
	
	@SuppressWarnings("resource")
	public static boolean booking(List<Customer> arrli) {
		Scanner sc = new Scanner(System.in);
		int num = arrli.get(0).getCid();
		int st = CustomerDAO.count(num);
				
		if(st>=1) {
			logger.info(ConsoleColors.ANSI_RED+"Sorry Aldready Booking Exists!!"+ConsoleColors.ANSI_RESET);
			
			return false;
		}
		logger.info(ConsoleColors.ANSI_GREEN+"Select a cab type to book");
		logger.info(" _____________________________________________ ");
		logger.info("|1.Mini\t2.Micro\t3.Sedan\t4.SUV\t5.Prev Menu |");
		logger.info("|_____________________________________________|");
		int ch1 = sc.nextInt();
		Customer c = arrli.get(0);
		int cid=c.getCid();
		String fname = c.getFname();
		String mobno = c.getMobno();
		logger.info("1.Enter your Current City");
		String city = sc.next();
		String pickup="";
		String drop="";
		city=CustomerDAO.checkCity(city);
		if(city!=null && !city.isEmpty()) {
			int t=0;
			do {
				if(t>1)
					logger.warn("Same location for pickup and drop");
				logger.info("1.Enter your PickUp Location");
				pickup = sc.next();
				logger.info("2.Enter your Destination"+ConsoleColors.ANSI_RESET);
				drop = sc.next();
				t++;
			}
			while(pickup.equals(drop));
			
		}
		else {
			logger.info(ConsoleColors.ANSI_RED+"Sorry our services are Unavailable in your city "+city+ConsoleColors.ANSI_RESET);
			logger.info(ConsoleColors.ANSI_GREEN+"ThankYou !!!");
			System.exit(0);
		}
		List<Integer> li = DriverDAO.getDrivers("not booked",city);
		int did=0;
		if(li.isEmpty()) {
			logger.info(ConsoleColors.ANSI_RED+"Sorry!! No Drivers Available"+ConsoleColors.ANSI_RESET);
			return false;
		}
		else
			did=li.get(0);
		String s = ConsoleColors.ANSI_GREEN+" |*| Choose a CabID to book from the following menu"+ConsoleColors.ANSI_RESET;
		switch(ch1) {
		
		case 1:
			if(CustomerDAO.availableCab("MINI")) {
				logger.info(s);
				String cabid = sc.next();
				if(CustomerDAO.bookCab(cabid,cid,fname,mobno,did,pickup,drop))
					return true;
				return false;
				}
				Displayer.nocabs("MINI");
				return false;
		case 2:
			if(CustomerDAO.availableCab("MICRO")) {
				logger.info(s);
				String cabid = sc.next();
				if(CustomerDAO.bookCab(cabid,cid,fname,mobno,did,pickup,drop)) 
					return true;
				return false;
				}
				Displayer.nocabs("MICRO");
				return false;
		case 3:
			if(CustomerDAO.availableCab("SEDAN")) {
				logger.info(s);
				String cabid = sc.next();
				if(CustomerDAO.bookCab(cabid,cid,fname,mobno,did,pickup,drop)) {
					
					return true;
				}
				
				return false;
			}
			else {
				Displayer.nocabs("SEDAN");
				
				return false;
			}
		case 4:
			if(CustomerDAO.availableCab("SUV")) {
				logger.info(s);
				String cabid = sc.next();
				if(CustomerDAO.bookCab(cabid,cid,fname,mobno,did,pickup,drop)) {
					
					return true;
				}
				
				return false;
			}
			else {
				Displayer.nocabs("SUV");
				
				return false;
			}
		default:
			return false;
		}
		
	}
}
