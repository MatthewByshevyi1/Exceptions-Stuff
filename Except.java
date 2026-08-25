
/**
 * Except.java 
 *
 * @author:
 * Assignment #:
 * 
 * Brief Program Description:
 * 
 *
 */

public class Except 
{
   public static void main(String[] args)
   {
       int[] nums = {1, 2, 3};
       
        //System.out.println(nums[-1]);
       
       try{
           System.out.println(nums[-1]);
       }
       catch(Exception e){
           System.out.println("Invalid location");
       }
   }
}
