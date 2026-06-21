package com.DemoBlaze.utils;

public class TimeManager {
    //return the data  can use at as name for screenshots or logs
    public static String getTimestamp() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd_hh-mm-ss").format(new java.util.Date());
    }

    //return timestamp for each data may use as id or to identify the uniqueness
    public static String getCurrentTimeInMillis() {
        return Long.toString(System.currentTimeMillis());
    }


}
