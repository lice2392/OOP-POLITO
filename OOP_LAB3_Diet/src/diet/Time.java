package diet;

import java.time.LocalTime;

public class Time {
	
	/**
	 * Checks if the string containing a time is correct and is in the format "HH:MM"
	 * 
	 * @param orario string containing a time
	 * @return true if the time is valid, false otherwise
	 */
	public static boolean isOraGiusta(String orario) {
		String[] parti;
		int ora, minuti;
		
		// Split the time into hours and minutes
        parti = orario.split(":");

        // Check that each time contains exactly two parts
        if (parti.length != 2)
            return false;

        // Check that hours and minutes contain two digits
        if (!parti[0].matches("[0-9]{2}") || !parti[1].matches("[0-9]{2}"))
            return false;

        // Convert hours and minutes into integers
        ora = Integer.parseInt(parti[0]);
        minuti = Integer.parseInt(parti[1]);

        // Check that hours and minutes are within valid ranges
        if (ora > 23 || ora < 0 || minuti < 0 || minuti > 59)
            return false;
		return true;
	}

	
	/**
	 * Checks if the string containing a time is a morning time slot.
	 * 
	 * @param orario string containing a time
	 * @return true if the time is in the morning, false otherwise
	 */
	public static boolean isOrarioAM(LocalTime orario) {
		return !orario.isBefore(LocalTime.MIDNIGHT) && orario.isBefore(LocalTime.NOON);
	}
	
	
	/**
	 * Checks if the string containing a time is an afternoon/evening time slot.
	 * 
	 * @param orario string containing a time
	 * @return true if the time is in the afternoon or evening, false otherwise
	 */	
	public static boolean isOrarioPM(LocalTime orario) {
		return !orario.isBefore(LocalTime.NOON) && !orario.isAfter(LocalTime.parse("23:59"));
	}

}
