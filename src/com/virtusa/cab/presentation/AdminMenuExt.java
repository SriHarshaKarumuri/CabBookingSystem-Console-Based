package com.virtusa.cab.presentation;

import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.virtusa.cab.dao.AdminDAO;
import com.virtusa.cab.dao.CustomerDAO;
import com.virtusa.cab.dto.Drivers;
import com.virtusa.cab.validations.Validator;

public class AdminMenuExt {
	
	private static final Logger logger = LogManager.getLogger(AdminMenuExt.class);
	
	private AdminMenuExt() {
		
	}
	
	public static final Scanner sc = new Scanner(System.in);
	
	public static boolean customerMenu() {
		int cus=0;
		int choice=0;
		do {
			logger.info(ConsoleColors.ANSI_GREEN+" |*| 1.AddCustomer\t2.DeleteCustomers\t3.ShowCustomers\t4.PreviousMenu"+ConsoleColors.ANSI_RESET);
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				try {
					CustomerCreate.createCustomer();
				}
				catch(Exception e) {
					logger.warn(ConsoleColors.ANSI_RED+e.getMessage()+ConsoleColors.ANSI_RESET);
				}
				
				cus=1;
				break;
			case 2:
				if(AdminDAO.showCustomers()) {
					int cus1=0;
					do {
						logger.info(ConsoleColors.ANSI_GREEN+" |*| 1.Enter CustomerID to delete 2.PreviousMenu"+ConsoleColors.ANSI_RESET);
						int ch = sc.nextInt();
						if(ch==1) {
							int cusid = sc.nextInt();
							if(AdminDAO.deleteCustomer(cusid))
								logger.info(ConsoleColors.ANSI_GREEN+" |*| Customer Removed"+ConsoleColors.ANSI_RESET);
							else {
								logger.warn(ConsoleColors.ANSI_RED+" |*| Error in removing customer"+ConsoleColors.ANSI_RESET);
								cus1=1;
							}
						}
							else {
								logger.info(" |*| Back to prev menu");
								cus1=0;
							}
						
						}
					while(cus1==1);
				}
				else {
					logger.warn(ConsoleColors.ANSI_RED+"No Customers Found"+ConsoleColors.ANSI_RESET);
				}
				cus=1;
				break;
			case 3:
				if(!AdminDAO.showCustomers())
					logger.info(ConsoleColors.ANSI_GREEN+
							" |*| No Customers found IN DB"+ConsoleColors.ANSI_RESET);
				cus=1;
				break;
				
			default:
				logger.info(" |*| Previous Menu --->");
				return true;
			}
		}
		while(cus==1);
		sc.close();
		return false;
	}
	
	
	
	public static boolean bookingMenu() {
		
		int cus=0;
		do {
			logger.info(ConsoleColors.ANSI_GREEN+" |*| 1.Show Bookings\t 2.Cancel Booking\t 3.Previous Menu"+ConsoleColors.ANSI_RESET);
			switch(sc.nextInt()) {
			case 1:
				if(!AdminDAO.showBookings())
					logger.info(ConsoleColors.ANSI_RED
							+" |*| No Bookings Done!!"+ConsoleColors.ANSI_RESET);
				cus=1;
				break;
			case 2:
				if(AdminDAO.showBookings()) {
					logger.info(ConsoleColors.ANSI_GREEN
							+" |*| Select BookingID to Cancel"+ConsoleColors.ANSI_RESET);
					int bid = sc.nextInt();
					if(CustomerDAO.cancelBooking(bid))
						logger.info(ConsoleColors.ANSI_GREEN+" |*| Booking has been Cancelled"+ConsoleColors.ANSI_RESET);
					else
						logger.warn(ConsoleColors.ANSI_RED+" |*| Facing Issue with Cancellation of booking"+ConsoleColors.ANSI_RESET);
				}
				else
					logger.info(ConsoleColors.ANSI_GREEN+" |*| No Bookings to Cancel!!"+ConsoleColors.ANSI_RESET);
				cus=1;
				break;
			default:
				logger.info(" |*| Previous Menu ----->");
				return true;
			}
		}
		while(cus==1);
		sc.close();
		return false;
	}
	
	
	public static boolean cabMenu() {
		
		int cus=0;
		do {
			logger.info(ConsoleColors.ANSI_GREEN+" |*| 1.Add a Cab\t 2.Show all Cabs\t3.Delete a Cab\t4.Previous Menu"+ConsoleColors.ANSI_RESET);
			switch(sc.nextInt()) {
			case 1:
				logger.info(ConsoleColors.ANSI_GREEN+" |*| enter cab details to enter"+ConsoleColors.ANSI_RESET);
				boolean id =true;
				boolean name = true;
				boolean type=true;
				String cabid="";
				String cabtype="";
				String cabname="";
				do {
					logger.info(ConsoleColors.ANSI_CYAN+" |*| Enter CabID Note:Should start with c"+ConsoleColors.ANSI_RESET);
					cabid = sc.next();
					if(cabid.startsWith("c"))
						id=false;
					else
						logger.warn(ConsoleColors.ANSI_RED+"CabID Invalid");
				}while(id);
				
				do {
					logger.info(" |*| enter cab name"+ConsoleColors.ANSI_RESET);
					cabname = sc.next();
					if(cabname!=null)
						name=false;
					else
						logger.warn("CabName Invalid");
				}while(name);
				
				String cabstatus = "not booked";
				

				do {
					logger.info(ConsoleColors.ANSI_GREEN+" |*| enter cab type\n1.MINI 2.MICRO 3.SEDAN "
							+ "4.SUV all are case senstive"+ConsoleColors.ANSI_RESET);
					cabtype = sc.next();
					if(cabtype.equals("MINI") || cabtype.equals("MICRO") || cabtype.equals("SEDAN") || cabtype.equals("SUV"))
						type=false;
					else
					{
						logger.warn(ConsoleColors.ANSI_RED+"Wrong Type Given"+ConsoleColors.ANSI_RESET);
						type=true;
					}
				}while(type);
				
				if(AdminDAO.addCab(cabid, cabname, cabstatus, cabtype))
					logger.info(ConsoleColors.ANSI_GREEN+" |*| Cab added success"+ConsoleColors.ANSI_RESET);
				else
					logger.warn(ConsoleColors.ANSI_RED+" |*| Wrong details entered please follow instructions"+ConsoleColors.ANSI_RESET);
				cus=1;
				break;
			case 2:
				if(!AdminDAO.showCabs())
					logger.info(" |*| No Cabs found Please add Cabs for bookings");
				cus=1;
				break;
			case 3:
				if(AdminDAO.showCabs()) {
					String cabids=sc.next();
					if(AdminDAO.delCabs(cabids))
						logger.info("Cab Deleted Success!!");
					else
						logger.error("Error in Cab Deletion");
				}
				else
					logger.info("No Cabs Found to Delete!!");
				cus=1;
				break;

			default:
				logger.info(" |*| Previous Menu ------->");
				return true;
			}
		}
		while(cus==1);
		sc.close();
		return false;
	}
	
	public static boolean driverMenu() {
		
		int st= 1;
		do {

			logger.info("1.Add Driver\t2.Show All Drivers\t3.Delete Driver\t4.PreviousMenu");
			int ch = sc.nextInt();
			try {
				if(ch==1) {
					logger.info("Enter Driver Name");
					String name = "";
					boolean e=true;
					do {
						name = sc.next();
						if(!Validator.name(name))
							e=false;
						else 
							logger.warn(ConsoleColors.ANSI_RED+"Invalid Format"+ConsoleColors.ANSI_RESET);
					}while(e);
					String status="not booked";
					String pwd="somepwd";
					String city="";
					boolean t = true;
					do {
						logger.info("Enter City");
						city=CustomerDAO.checkCity(sc.next());
						if(city!=null)
							t=false;
						else {
							logger.info(ConsoleColors.ANSI_RED+"No City Found."+ConsoleColors.ANSI_RESET);
							t=true;
						}
					}while(t);
					Drivers d = new Drivers();
					d.setDname(name);
					d.setDstatus(status);
					d.setPwd(pwd);
					d.setCity(city);
					if(AdminDAO.registerDriver(d))
						logger.info(ConsoleColors.ANSI_GREEN+"Driver Added Success"+ConsoleColors.ANSI_RESET);
					else
						logger.error(ConsoleColors.ANSI_RED+"Error Occured In Driver Registration"+ConsoleColors.ANSI_RESET);
					st=1;
				}
				else if(ch==2) {
					List<Drivers> li;
					li=AdminDAO.showAllDrivers();
					if(li.isEmpty()) {
						logger.info(ConsoleColors.ANSI_GREEN+"No Drivers Found"+ConsoleColors.ANSI_RESET);
					}
					else
					{
						Displayer.allDrivers(li);
						st=1;
					}
				}
				else if(ch==3) {
					List<Drivers> li;
					li=AdminDAO.showAllDrivers();
					if(li.isEmpty()) {
						logger.info(ConsoleColors.ANSI_GREEN+"No Drivers Found"+ConsoleColors.ANSI_RESET);
					}else {
						Displayer.allDrivers(li);
						logger.info(ConsoleColors.ANSI_GREEN+"Enter Driver ID to delete"+ConsoleColors.ANSI_RESET);
						String id = sc.next();
						if(AdminDAO.deleteDriver(Integer.parseInt(id)))
							logger.info(ConsoleColors.ANSI_GREEN+"Driver Deleted"+ConsoleColors.ANSI_RESET);
						else
							logger.info("No Driver ID found to delete"+ConsoleColors.ANSI_RESET);
					}
					
					st=1;
				}
				else
				{
					logger.info("--> Previous Menu");
					return true;
				}
			}
			catch(Exception e) {
				e.printStackTrace();
				st=1;
			}
		}
		while(st==1);
		
		return false;
	}



	public static boolean cityMenu() {
		int t=1;
		do {
			logger.info(ConsoleColors.ANSI_GREEN+"1.Show Cities\t2.Add City\t3.Delete a City\t4.Previous Menu"+ConsoleColors.ANSI_RESET);
			int ch = sc.nextInt();
			if(ch==1) {
				List<String> li = AdminDAO.showCity();
				Displayer.showallCity(li);
				t=1;
			}
			else if(ch==2) {
				logger.info(ConsoleColors.ANSI_GREEN+"Enter the City Name"+ConsoleColors.ANSI_RESET);
				String city = sc.next();
				if(AdminDAO.addCity(city)) {
					logger.info(ConsoleColors.ANSI_GREEN+"City added Successfully"+ConsoleColors.ANSI_RESET);
				}
				else
					logger.warn(ConsoleColors.ANSI_RED+"City Insertion Error Occured"+ConsoleColors.ANSI_RESET);
				t=1;
			}
			else if(ch==3) {
				List<String> li = AdminDAO.showCity();
				if(Displayer.showallCity(li)) {
					logger.info(ConsoleColors.ANSI_GREEN+"Enter City Name to Delete"+ConsoleColors.ANSI_RESET);
					String delcity = sc.next();
					if(AdminDAO.delCity(delcity))
						logger.info(ConsoleColors.ANSI_GREEN+"City Deleted Success"+ConsoleColors.ANSI_RESET);
					else
						logger.warn(ConsoleColors.ANSI_RED+"Error in Removing City"+ConsoleColors.ANSI_RESET);
				}
				else {
					logger.info(ConsoleColors.ANSI_GREEN+"No Cities Found"+ConsoleColors.ANSI_RESET);
				}
				t=1;
			}
			else
			{
				logger.info("Previous Menu --->");
				return true;
			}
			
		}while(t==1);
		return false;
	}

}
