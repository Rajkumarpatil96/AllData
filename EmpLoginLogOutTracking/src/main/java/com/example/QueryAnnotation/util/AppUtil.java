package com.example.QueryAnnotation.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class AppUtil {

	public static String getTimeStamp() throws ParseException {
		SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		return f.format(new Date());
	}

	public static String getTotalTime(String t1, String t2) throws ParseException {

		SimpleDateFormat smpdate = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		Date time1 = smpdate.parse(t1);
		System.out.println("time1 ::" +t1);
		SimpleDateFormat smpdate2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		Date time2 = smpdate2.parse(t2);
		System.out.println("time2 ::" +t2);
		long difference_In_Time = time2.getTime() - time1.getTime();
		
		long diffInSeconds = TimeUnit.MILLISECONDS.toSeconds(difference_In_Time);
		
		long difference_In_Seconds = (difference_In_Time / 1000) % 60;
		String strLong = Long.toString(diffInSeconds);
		return strLong;

	}

}
