// 11. University Ending Score & Honors Standing Converter
// Scenario
// At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) 
// into a percentage, converts percentage to a 10-point score (percentage / 10.0), 
// and checks honors: >= 8.5 earns 'First Division with Distinction' 
// (only if every single subject mark is >= 50), >= 6.0 earns 'First Division',
//  >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
// Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, 
// and ending standing.
// Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
// Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
// Problem Requirement
// Convert 3 subject marks to percentage, 10-point score, and academic standing 
// obeying subject 
// floors.
// Sample Input
// Marks: 92, 88, 90
// Sample Output
// Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
import java.util.*;
public class ScoreU {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int avg=(a+b+c)/3;
        System.out.println("Percentage "+avg+"%");
        double score=avg/10.0;
        System.out.println("Score: "+score+"/10");
        if(score>=8.5 && a>=50 && b>=50 && c>=50){
            System.out.println("Standing: First Division with Distinction");
        }
        else if(score>=6.0){
            System.out.println("Standing: First Division");
        }
        else if(score>=4.0){
            System.out.println("Standing: Pass");
        }
        else{
            System.out.println("Standing: Fail");
        }
    }
}
