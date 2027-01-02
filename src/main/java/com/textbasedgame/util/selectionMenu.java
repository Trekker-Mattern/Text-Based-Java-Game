package com.textbasedgame.util;

import java.util.ArrayList;

import com.textbasedgame.items.equipables;

public class selectionMenu{
	/**
	 * @param ArrayList<objects> list - list of items 
	 * @param String response - user input
	 * @return Integer greater than or equal to 0 iff value is found or word matches items .toString() | 
	 * integer correlates to index
	 * @return -1 if nothing is found
	 */
	public static Integer selectScreenToInteger(ArrayList<?> list, String resp)  {
	
		Integer retVal = response.parseInt(resp, false, false);
		if(retVal <= list.size() && retVal > 0){
			return retVal-1;
		}
		int count = 0;
		for (Object object : list) {
			if (object == null) {count++; continue;}
			if (object instanceof equipables){
				if(((equipables)object).getItemName().toLowerCase().equals(resp.strip().toLowerCase())){
					return count;
				}
			}
			if (object.toString().toLowerCase().equals(resp.strip().toLowerCase())) {
				return count;
			}
			count++;
		}
		return -1;	
	}
	/**
	 *	Attempts to parse Integer from user input, Then returns the 0 - based index of the found item
	 *	@param Object[] list - list of objects to be parsed through
	 *	@param String response - user input to be converted to integer and then used as a comparison if not an integer
	 *	@return 0-based index of found int
	 */
	public static Integer selectScreenToInteger(Object[] list, String resp)  {
	
		Integer retVal = response.parseInt(resp, false, false);
		if(retVal <= list.length && retVal > 0){
			return retVal-1;
		}
		int count = 0;
		for (Object object : list) {
			if(object == null) {count++; continue;}
			if (object.toString().toLowerCase().equals(resp.strip().toLowerCase())) {
				return count;
			}
			count++;
		}
		return -1;	
	}
}
