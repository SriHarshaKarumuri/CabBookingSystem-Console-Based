package com.virtusa.cab.presentation;

import java.util.List;
import java.util.ListIterator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.virtusa.cab.dto.Drivers;

public class Displayer {
	
	private Displayer() {
		
	}
	
	private static Logger logger = LogManager.getLogger(Displayer.class);
	public static final String ANSI_CYAN = "\u001B[36m";
	
	public static void welcome(String email) {
		logger.info(ConsoleColors.ANSI_CYAN+"|*| Welcome "+email+"\n||*| Enter Your Password :-"+ConsoleColors.ANSI_RESET);
	}
	
	public static void cabs(String cabid,String cabname,String status,String type) {
		
	while(cabid.length()<10) {
		cabid+=" ";
	}
	while(cabname.length()<20) {
		cabname+=" ";
	}
	while(status.length()<15) {
		status+=" ";
	}
	while(type.length()<10) {
		type+=" ";
	}
		logger.info(ConsoleColors.ANSI_YELLOW+"\t"+cabid+cabname+status+type+ConsoleColors.ANSI_RESET);
	}
	
	public static void nocabs(String type) {
		logger.info(ConsoleColors.ANSI_RED+" |*| No "+type+" Cabs are Available right now !!!"+ConsoleColors.ANSI_RESET);
	}
	
	public static void bookings(int bid,int cid,String fname,String mobno,String cab_id,String cabname,int did,String pickup,String drop) {
		String bbid = String.valueOf(bid);
		String ccid = String.valueOf(cid);
		String ddid = String.valueOf(did);
		
		while(bbid.length()<6) {
			bbid+=" ";
		}
		while(ccid.length()<5) {
			ccid+=" ";
		}
		while(fname.length()<15) {
			fname+=" ";
		}
		while(mobno.length()<15) {
			mobno+=" ";
		}
		while(cab_id.length()<10) {
			cab_id+=" ";
		}
		while(cabname.length()<20) {
			cabname+=" ";
		}
		while(ddid.length()<10) {
			ddid+=" ";
		}
		while(pickup.length()<20) {
			pickup+=" ";
		}
		while(drop.length()<20) {
			drop+=" ";
		}
		
		logger.info(ConsoleColors.ANSI_YELLOW+"\t"+bbid+ccid+fname+mobno+cab_id+cabname+ddid+pickup+drop+ConsoleColors.ANSI_RESET);
	}
	
	public static void nobookings() {
		logger.info(ConsoleColors.ANSI_RED+" |*| No Bookings Found"+ConsoleColors.ANSI_RESET);
	}
	
	public static void showCustomers(int id,String fname,String email,String pass,String mobno) {
		
		String iid = String.valueOf(id);
		
		while(iid.length()<4) {
			iid+=" ";
		}
		while(fname.length()<10) {
			fname+=" ";
		}
		while(email.length()<25) {
			email+=" ";
		}
		while(pass.length()<10) {
			pass+=" ";
		}
		while(mobno.length()<10) {
			mobno+=" ";
		}
		
		
		logger.info(ConsoleColors.ANSI_YELLOW+" |*| "+iid+"\t"+fname+"\t"+email+"\t"+pass+"\t"+mobno+ConsoleColors.ANSI_RESET);
	}
	
	public static boolean showallCity(List<String> li) {
		if(li.isEmpty()) {
			logger.warn(ConsoleColors.ANSI_RED+"No Cities Found"+ConsoleColors.ANSI_RESET);
			return false;
		}
		else {
			ListIterator<String> itr = li.listIterator();
			while(itr.hasNext()) {
			logger.info(ConsoleColors.ANSI_YELLOW+"\t"+itr.next()+ConsoleColors.ANSI_RESET);
			}
		}
		return true;
	}
	
	public static void allDrivers(List<Drivers> li) {
		for(int i=0;i<li.size();i++) {
			String did = String.valueOf(li.get(i).getDid());
			String dname = li.get(i).getDname();
			String dstatus = li.get(i).getDstatus();
			String pwd = li.get(i).getPwd();
			String cit = li.get(i).getCity();
			while(did.length()<10) {
				did+=" ";
			}
			while(dname.length()<15) {
				dname+=" ";
			}
			while(dstatus.length()<25) {
				dstatus+=" ";
			}
			while(pwd.length()<15) {
				pwd+=" ";
			}
			
			logger.info(ConsoleColors.ANSI_YELLOW+did+dname+dstatus+pwd+cit+ConsoleColors.ANSI_RESET);
	}
	}
}
