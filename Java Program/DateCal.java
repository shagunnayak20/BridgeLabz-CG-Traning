// 3. Calendar Next-Day Date Rollover Calculator
// Scenario
// Before sending scheduled reminder letters at Meridian Bank, 
//clerk Vikram checks what tomorrow's exact calendar date will be 
//from any given day, month, and year—correctly rolling over 30-day months,
//31-day months, leap-year February (29 days vs 28 days), 
//and December 31 into January 1 of the next year.
// Compute tomorrow's exact date starting from 28-02-2024 and 
//verify it rolls smoothly to 29-02-2024.
// Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
// Year Rollover: December 31 moves to 01-01 of (year + 1).
// Problem Requirement
// Calculate the exact next calendar date accounting for month lengths,
//leap years, and year rollover.
// Sample Input
// Current Date: 28-02-2024
// Sample Output
// Next Date: 29-02-2024
import java.util.*;
public class DateCal
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
		String s = sc.next();
        String[] a = s.split("-");

        int d = Integer.parseInt(a[0]);
        int m = Integer.parseInt(a[1]);
        int y = Integer.parseInt(a[2]);
        
        int b=0;
        if(m==2){
           if(y % 400 == 0 || (y % 4 == 0 && y % 100 != 0)){
              b=29;
           }
           else{
               b=28;
           }
        }
          
        else if(m == 4 || m == 6 || m == 9 || m == 11){
            b=30;
        }
        if(d<b){
            d++;
        }
        else{
            d=1;

            if(m<12) {
                m++;
            }
            else{
                m=1;
                y++;
            }
        }

        System.out.println(d + "-" + m + "-" + y);
	}
}