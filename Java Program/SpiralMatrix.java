//  Spiral Clockwise 3x3 Warehouse Shelf Walk
// Scenario
// Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]),
//  inventory drone Zippy inspects every bin strictly along a clockwise
//  inward spiral—top row left-to-right, right column top-to-bottom, 
// bottom row right-to-left, left column bottom-to-top, then the center cell.
// Track top, bottom, left, and right boundaries narrowing inward
//  until every cell has been visited once.
// 1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), 
// left col (left++).
// 2. Output: Print all 9 visited bin numbers in spiral order.
// Problem Requirement
// Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
// Sample Input


// 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output


// Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
import java.util.*;
public class SpiralMatrix{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[][] arr=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        //boundaries
        int l=0;             
        int r=2;
        int b=2;
        int t=0;
        
        ArrayList<Integer> brr=new ArrayList<>();
        while(t<=b && l<=r){
            for(int i=l;i<=r;i++){ //left to right ,top remains same means same row and col changed
                brr.add(arr[t][i]);
            }
            t++; // increased row no
            for(int i=t;i<=b;i++){   // now from top to bottom as last element of first row is already visited we print from second row
                brr.add(arr[i][r]);  //row no changed col remains same
            }
            r--; //dec col 
            if(t<=b) {
                for(int i=r;i>=l;i--){
                    brr.add(arr[b][i]);
                }
                b--;
            }
            if(l<=r){
                for(int i=b;i>=t;i--){
                    brr.add(arr[i][l]);
                }
                l++;
            }
        }
        System.out.println(brr);
    } 
}