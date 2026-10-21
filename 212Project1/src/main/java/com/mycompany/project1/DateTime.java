package com.mycompany.project1;
public class DateTime implements IDateTime {
    private final int year;
    private final int month;
    private final int day;
    private final int hour;
    private final int minute;
    
    public DateTime(int year, int month, int day, int hour, int minute) {
        if (month < 1 || month > 12)
            throw new IllegalArgumentException("Month must be 1..12");
        if (day < 1 || day > 31)
            throw new IllegalArgumentException("Day must be 1..31");
        if (hour < 0 || hour > 23)
            throw new IllegalArgumentException("Hour must be 0..23");
        if (minute < 0 || minute > 59)
            throw new IllegalArgumentException("Minute must be 0..59");
        this.year = year;
        this.month = month;
        this.day = day;
        this.hour = hour;
        this.minute = minute;
    }
    
    public int getYear() { return year; }

    public int getMonth() { return month; }

    public int getDay() { return day; }

    public int getHour() { return hour; }

    public int getMinute() { return minute; }
    
    
    public static DateTime parse(String text) {
        String[] parts = text.trim().split(" ");   // {"10/28/2026", "08:45"}
        String[] date = parts[0].split("/");       // {"10", "28", "2026"}
        String[] time = parts[1].split(":");       // {"08", "45"}
        int month = Integer.parseInt(date[0]);
        int day = Integer.parseInt(date[1]);
        int year = Integer.parseInt(date[2]);
        int hour = Integer.parseInt(time[0]);
        int minute = Integer.parseInt(time[1]);
        return new DateTime(year, month, day, hour, minute);
    }

    
    public String format(){
        
        return twoDigits(month) + "/" + twoDigits(day) + "/" + year + " "
                + twoDigits(hour) + ":" + twoDigits(minute);
    }
    
     private String twoDigits(int x) {
        if (x < 10)
            return "0" + x;
        return "" + x;
    }
    
    public int compareTo(IDateTime other) {
        if (year != other.getYear())
            return year - other.getYear();
        if (month != other.getMonth())
            return month - other.getMonth();
        if (day != other.getDay())
            return day - other.getDay();
        if (hour != other.getHour())
            return hour - other.getHour();
        return minute - other.getMinute();
    }
    
    public String toString() {
        return format();
    }
    }
