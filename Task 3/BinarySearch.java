/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programmingass;

/**
 *
 * @author User
 */
public class BinarySearch {
    public static int binarySearch(int[] arr, int key, int low, int high){
      int index = -1;
      while (low <= high) 
      {
         int mid = (low + high) / 2;  
     
         if (key == arr[mid])
         {
            index = mid;
            break;
         }       
         else if (key < arr[mid] )
         {
            high = mid - 1;
         }      
         else if ( key > arr[mid] )
         {
            low = mid + 1;
         }
      }  
      return index;
   }
   public static void main(String[] args){
      int[] arr = {10,15,20,25,30,35,40,45,50,55};
      int key = 40; 
      int low = 0; 
      int high = arr.length-1;
   
      int index = binarySearch(arr,key,low,high);
   
      if (index == -1) 
      {
         System.out.println(key+" is not present");
      }
      else
         System.out.println(key+" is present at the index "+index);
   }
}
