// 10. Combined Access Rights Checker (View, Edit, Delete)
// Scenario
// At ArchiveVault, compact numeric permission masks encode three rights
//  inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example,
//  permission code 5 combines View (1) and Delete (4).
// Test permission code 5 against each right independently using paired number-flag checks
//  and print Yes/No beside each right.
// Flag Weights: View = 1, Edit = 2, Delete = 4.
// Separate Checks: Report Yes or No for View, Edit, and Delete independently.
// Problem Requirement
// Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
// Sample Input
// Permission Code: 5
// Sample Output
// Code 5 -> View: Yes | Edit: No | Delete: Yes
import java.util.*;
public class AccessChecker {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int code=sc.nextInt();
        int view=1;
        int edit=2;
        int delete=4;
        if(code==view){
            System.out.println("Code "+code +"-> View: Yes | Edit: No | Delete: No");
        }
        if(code==edit){
            System.out.println("Code "+code +"-> View: No | Edit: Yes | Delete: No");
        }
        if(code==delete){
            System.out.println("Code "+code +"-> View: No | Edit: No | Delete: Yes");
        }
        if(code==view+edit){
            System.out.println("Code "+code +"-> View: Yes | Edit: Yes | Delete: No");
        }
        if(code==view+delete){
            System.out.println("Code "+code +"-> View: Yes | Edit: No | Delete: Yes");
        }
        if(code==delete+edit){
            System.out.println("Code "+code +"-> View: No | Edit: Yes | Delete: Yes");
        }
        if(code==delete+view+edit){
            System.out.println("Code "+code +"-> View: Yes | Edit: Yes | Delete: Yes");
        }
    }
}


// there are only 7 combinations for view,edit and delete
//V,E,D,VE,VD,ED,VDE
//we can do this by ternary operator like if
//code is 1,3,5,7--> view permission is accessible
//code is 2,3,6,7-->edit permission is accessible
//code is 4,5,6,7-->delete permission is accessible