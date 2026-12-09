/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class DateTime implements IDateTime{
    
   int day;
    int month;
    int year;
    int hour;
    int minute;

   
    //month/day/year hour:minute
    public DateTime (String dt)
    {
        dt = dt.trim();
        int first_S  = dt.indexOf('/');
        int second_S  = dt.lastIndexOf('/');
        int space = dt.lastIndexOf(' ');
        int first_dots = dt.indexOf(':');

                
        this.month = Integer.parseInt(dt.substring(0,first_S));
        this.day = Integer.parseInt(dt.substring(first_S+1, second_S));
        this.year = Integer.parseInt(dt.substring( second_S+1, space));
        this.hour = Integer.parseInt(dt.substring( space+1 , first_dots));
        this.minute = Integer.parseInt(dt.substring( first_dots+1));
        
    }
    
    public DateTime ( int year1, int month1, int day1 , int hour1, int mintue1)
    {
        this.year = year1;
        this.month = month1;
        this.day = day1;
        this.hour = hour1;
        this.minute = mintue1;
    }

    public DateTime ( IDateTime dt)
    {
        this.year = dt.getYear();
        this.month = dt.getMonth();
        this.day = dt.getDay();
        this.hour = dt.getHour();
        this.minute = dt.getMinute();
    }
    
    //return year (e.g., 2026). 
    @Override
    public int getYear()
    {
        return year;
    }

    //return month in [1..12]. 
    @Override
    public int getMonth()
    {
        return month;
    }

    //return day in [1..31]. 
    @Override
    public int getDay()
    {
        return day;
    }

    //return hour in [0..23]. 
    @Override
    public int getHour()
    {
        return hour;
    }

    //return minute in [0..59]. 
    @Override
    public int getMinute()
    {
        return minute;
    }

    //Formats this date/time for display (e.g., "MM/DD/YYYY HH:MM").
    @Override
    public String format()
    {
        String str = "";
        str += String.format("%02d" , month) + "/";
        str += String.format("%02d" , day) + "/";
        str += String.format("%04d" , year) + " ";
        str += String.format("%02d" , hour) + ":";
        str += String.format("%02d" , minute) ;
        return str;
    }
    
    /**
     * Compares this date/time with another chronologically: by year, then
     * month, then day, then hour, then minute. Returns a negative integer,
     * zero, or a positive integer as this date/time is earlier than, equal
     * to, or later than the other date/time. This ordering is what
     * schedulePrivateRide and scheduleSharedRide must use to detect whether
     * two time ranges overlap.
     */
     
    @Override
    public int compareTo(IDateTime other)
    {
        if (this.year != other.getYear())
            return (this.year - other.getYear());
        else if (this.month != other.getMonth())
            return (this.month - other.getMonth());
        else if (this.day != other.getDay())
            return (this.day - other.getDay());
        else if (this.hour != other.getHour())
            return (this.hour - other.getHour());
        return (this.minute - other.getMinute());
    }

} 

