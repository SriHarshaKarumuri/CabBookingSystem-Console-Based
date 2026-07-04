package com.virtusa.cab.presentation;

import java.util.List;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.virtusa.cab.dao.CustomerDAO;
import com.virtusa.cab.dto.Customer;
import com.virtusa.cab.validations.Validator;

public class CustomerMenu {
	private static final Logger logger = LogManager.getLogger(CustomerMenu.class);
	
	private CustomerMenu() {
		
	}
	
	public static final String ANSI_RESET = "\u001B[0m";
	public static final String ANSI_BLACK = "\u001B[30m";
	public static final String ANSI_RED = "\u001B[31m";
	public static final String ANSI_GREEN = "\u001B[32m";
	public static final String ANSI_YELLOW = "\u001B[33m";
	public static final String ANSI_BLUE = "\u001B[34m";
	public static final String ANSI_PURPLE = "\u001B[35m";
	public static final String ANSI_CYAN = "\u001B[36m";
	public static final String ANSI_WHITE = "\u001B[37m";
	
	@SuppressWarnings("resource")
	public static void customerMenu(String email) {
		Scanner sc = new Scanner(System.in);
		String fname=CustomerDAO.validateEmail(email);
		
		if(fname!=null) {
			Displayer.welcome(fname);
			List<Customer> arrli;
			String pwd = sc.next();
			arrli=CustomerDAO.validateLogin(email,pwd);
		
			if(!arrli.isEmpty()) {
				Customer c = arrli.get(0);
				int cid = c.getCid();
				int d=0;
				do {
					logger.info(ANSI_GREEN+" |*| 1.Book Cab\t 2.Show Bookings\t 3.Cancel Booking\t"
						+ "4.Update Info\t5.LogOut"+ANSI_RESET);
					int choice = sc.nextInt();
					switch(choice) {
					case 1:
						try {
							if(CabBooking.booking(arrli))
							{
								logger.info(ANSI_GREEN+" |*| Booking Success"+ANSI_RESET);
							}
							else {
								logger.warn(ANSI_RED+" |*| Booking Failed"+ANSI_RESET);
							}	
						}
						catch(Exception e) {
							System.out.println(e);
							logger.warn(ANSI_RED+e.getMessage()+ANSI_RESET);
						}
						
						d=1;
						break;
						
					case 2:
						try {
							if(!CustomerDAO.showBookings(cid))
								Displayer.nobookings();
						}
						catch(Exception e) {
							logger.warn(ANSI_RED+e.getMessage()+ANSI_RESET);
						}
						
						d=1;
						break;
						
					case 3:
						try {
							if(CustomerDAO.showBookings(cid))
							{
								logger.info(ANSI_GREEN+" |*| Select bookingID to cancel"+ANSI_RESET);
								int bid = sc.nextInt();
								if(CustomerDAO.cancelBooking(bid)) {
									logger.info(ANSI_GREEN+" |*| Your Booking has been Cancelled"+ANSI_RESET);
									}
								else {
									logger.warn(ANSI_RED+" |*| Cancellation Failed"+ANSI_RESET);
									}	
							}
							else
								logger.info(ANSI_GREEN+" |*| No Bookings to Cancel"+ANSI_RESET);
						}
						catch(Exception e) {
							logger.warn(ANSI_RED+e.getMessage()+ANSI_RESET);
						}
						
						d=1;
						break;
						
					case 4:
						logger.info(ANSI_YELLOW+"Name:      "+arrli.get(0).getFname());
						logger.info(ANSI_YELLOW+"EmailID:   "+arrli.get(0).getEmail());
						logger.info(ANSI_YELLOW+"Mobile:    "+arrli.get(0).getMobno()+ANSI_RESET);
						
							logger.info(ANSI_GREEN+"1.Update Info\t2.Back"+ANSI_RESET);
							String choi = sc.next();
							if(choi.equals("1")) {
								String pass="";
								String name="";
								boolean n = true;
								boolean p=true;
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
									logger.info(ConsoleColors.ANSI_GREEN+"Enter password"+ConsoleColors.ANSI_RESET);
									pass = sc.next();
									if(Validator.pwd(pass))
										p=false;
									else
										logger.warn(ConsoleColors.ANSI_RED+"Wrong type of Password Retype pass"+ConsoleColors.ANSI_RESET);
								}while(p);
								
								if(CustomerDAO.updateInfo(name,pass,arrli.get(0).getCid()))
									logger.info(ANSI_GREEN+"Profile Updated"+ANSI_RESET);
								else
									logger.info(ANSI_GREEN+"Profile Update Error"+ANSI_RESET);
						}
							d=1;
							break;
						
					default :
						logger.info(ANSI_GREEN+" |*| ThankYou !!!");
						System.exit(0);
					}
				}while(d==1);
			}
			
			else {
				logger.warn(ANSI_RED
						+" |*| Wrong Password.Login Again");
				System.exit(0);
			}
			
		}
			
		else 
			{
			logger.info(ANSI_RED+" |*| No Account Found with given Mail"+ANSI_RESET);
			logger.info(ANSI_GREEN+"1.Register For a new Customer Account\t2.Exit"+ANSI_RESET);
				int regch = sc.nextInt();
				if(regch==1)
					CustomerCreate.createCustomer();
				else
					System.exit(0);
			}
		}
}