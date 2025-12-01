
/**
 * Write a description of class lem1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class lem1
{
 public static void main (String [] args ) {
     Scanner input = new Scanner(System.in);
     
     while(true){
         System.out.print("Please input a number between ( 1 to 100): ");
         int userInput=input.nextInt();
         if(userInput>=1 && userInput<=100){
             break;
         }
     }
 }
}