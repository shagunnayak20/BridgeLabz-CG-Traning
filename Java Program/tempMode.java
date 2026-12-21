// 9. Smart Thermostat Seasonal Energy Mode Selector
// Scenario
// At GreenTower Offices, the facility panel selects an air-conditioning mode from season
//  ('S' Summer, 'W' Winter) and current room temperature in Celsius.
//  In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool',
//  <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 
// 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
// Determine the active mode for Summer at 26 C and display recommended target temperature.
// Season Choice: Branch cleanly on 'S' vs 'W'.
// Temp Thresholds: Apply matching cooling/heating bands and display active mode.
// Problem Requirement
// Select the thermostat operating mode from season letter and indoor temperature.
// Sample Input
// Season: 'S' (Summer) | Room Temp: 26 C
// Sample Output
// Season: Summer | Temp: 26 C -> Mode: Eco Cool
import java.util.*;
public class tempMode{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String season=sc.next();
        int temp=sc.nextInt();
        if(season.equals("S")){
            System.out.println("Season : Summer");
            if(temp>28){
                System.out.println("Temp: "+temp+"-> Mode : High Cool");
            }
            if(temp<28 && temp>23){
                System.out.println("Temp: "+temp+"-> Mode : Eco Cool");
            }
            if(temp<23){
                System.out.println("Temp: "+temp+"-> Mode : Fan only");
            }
        }
        if(season.equals("W")){
            System.out.println("Season : Winter");
            if(temp<16){
                System.out.println("Temp: "+temp+"-> Mode : High Heat");
            }
            if(temp<22 && temp>16){
                System.out.println("Temp: "+temp+"-> Mode : Eco Heat");
            }
            if(temp>22){
                System.out.println("Temp: "+temp+"-> Mode : Fan only");
            }
        }
    }
}