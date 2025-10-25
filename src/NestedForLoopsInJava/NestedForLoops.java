/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pc
 */
public class NestedForLoops 
{
    public static void main(String[] args)
    {
         int[][] arr = { {2,7,9}, {3,6,1}, {7,4,2} };
         
         for(int i = 0; i < 3; i++)
         {
             for(int j = 0; j < 3; j++)
             {
                 System.out.print(arr[i][j] + " ");
             }
             
             System.out.println();
         }
    }
}
