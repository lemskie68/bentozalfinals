
/**
 * Write a description of class lem5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class lem5
{
    public static void main(String []args){
        Scanner bogart = new Scanner(System.in);
        int numbers[]={2,3,5,7,9,3,45,1234,2134534,};
        
        while(true){
            System.out.println("List of Array");
            for(int x=0;x<numbers.length;x++){
                  System.out.print(numbers[x]+", ");
                
            }
            System.out.print("n\nEnter the specific value in the array: ");
            int num=bogart.nextInt();
            for(int x=0; x<numbers.length;x++){
                
            }
        }
    }

}