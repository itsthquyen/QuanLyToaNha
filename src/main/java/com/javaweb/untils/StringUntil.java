package com.javaweb.untils;

public class StringUntil {
	public static boolean checkString(String data) {
		if(data != null && !data.equals("")) {
			return true;
		}
		else {
			return false;
		}
	}
}
