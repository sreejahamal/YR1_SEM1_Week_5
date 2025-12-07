import java.util.Scanner;

/**
 * Write a description of class ReverseNumber here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ReverseNumber 
{
    public static void main(String[] args) 
    {
        Scanner val= new Scanner(System.in);
        
        int num;
        int temp;

        System.out.print("Enter any positive integer: ");
        num=val.nextInt();
        temp=0;

        while (num != 0) 
        {
            int z=num%10;
            temp =temp*10 + z;
            num=num/10;
        }

        System.out.print("Reversed number is: " + temp);
        
        
    }
    
}