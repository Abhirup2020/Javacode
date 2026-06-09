package jvfirstprogram;

import java.util.Calendar;
import java.util.Date;

public class PastFutureDate {

	 public static void main(String[] args) {

	        // Current date
	        Date currentDate = new Date();
	        System.out.println("Current Date: " + currentDate);

	        // Calendar object
	        Calendar cal = Calendar.getInstance();

	        // 5 days past
	        cal.add(Calendar.DAY_OF_MONTH, -5);
	        Date pastDate = cal.getTime();

	        System.out.println("Date 5 Days in Past: " + pastDate);

	        // Reset calendar to current date
	        cal = Calendar.getInstance();

	        // 17 days future
	        cal.add(Calendar.DAY_OF_MONTH, 17);
	        Date futureDate = cal.getTime();

	        System.out.println("Date 17 Days in Future: " + futureDate);
	    }
}
