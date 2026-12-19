// 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
// Scenario
// At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500,
//  'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base,
//  weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
// Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
// 1. Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
// 2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, 
// then multiply by total nights.
// Problem Requirement
// Compute total multi-night hotel charges combining room tier, season uplift, weekend fee,
//  and breakfast add-on.
// Sample Input


// Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
// Sample Output


// Nightly Rate : Rs 5850.003-Night Total: Rs 17550.00
import java.util.*;
public class HotelRate {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String r=sc.next();
        int n=sc.nextInt();
        String p=sc.next();
        String w=sc.next(); 
        String b=sc.next();
        double total=0;
        if(r.equals("S")){
            total+=2500;
        }
        else if(r.equals("D")){
            total+=4000;
        }
        else{
            total+=7000;
        }
        if(p.equals("Yes")){
            double a=(total*25)/100;
            total+=a;
        }
        if(w.equals("Yes")){
            total+=500;
        }
        if(b.equals("Yes")){
            total+=350;
        }
        System.out.printf("Nightly Rate :%.2f%n",total);
        double f=total*n;
        System.out.printf("Total : %.2f",f);
    }
}
