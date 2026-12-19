// Annual Personal Income Tax Progressive Slab Calculator
// Scenario
// At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
// Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.
// Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
// Cess: Add 4% cess on the computed base tax.
// Report: Print base tax, cess, total tax, and net take-home income.
// Problem Requirement
// Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.
// Sample Input
// Annual Taxable Income: Rs 1400000.00
// Sample Output
// Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00
import java.util.*;
public class TaxCal
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int tax=0;
		System.out.println("B1"+tax);
		if(n>300000 && n<700000){
		    int a=0;
		    a+=(n-300000);
		    tax+=((a*5)/100);
		}
		else{
		    if(n>700000){
    		    int a=400000;
    		    tax+=((a*5)/100);
		    }
		}
		System.out.println("B2 "+tax);
		if(n>700000 && n<1200000){
		    int a=0;
		    a=(n-700000);
		    tax+=((a*10)/100);
		    
		}
		else{
		    if(n>1200000){
    		    int a=500000;
    		    tax+=((a*10)/100);
		    }
		}
		System.out.println("B3 "+tax);
		if(n>1200000){
		    int a=n-1200000;
		    tax+=((a*15)/100);
		}
		System.out.println("Base tax "+tax);
		int c=0;
		c=(tax*4)/100;
		System.out.println("Cess "+c);
		int r=c+tax;
		System.out.println("Total "+r);
		int m=n-r;
		System.out.println("Net home "+m);
		
	}
}