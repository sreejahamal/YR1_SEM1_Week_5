import java.util.Scanner;

/**
 * Write a description of class Question_7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Calculator 
{
    public static void main(String[] args) 
    {
        Scanner val = new Scanner(System.in);
        char chosen;

        while (true) 
        {
            
            System.out.print("First: ");
            double num1=val.nextDouble();
            
            System.out.print("Second: ");
            double num2=val.nextDouble();
            
            System.out.print("choose your operator among +, -, *, / : 'L' to leave ");
            chosen=val.next().charAt(0);

            if (chosen=='L') {
                break;
            }

            double result = 0;
            
            if (chosen=='+') 
            {
                result=num1+num2;
            }
            else if (chosen=='-') {
                result=num1-num2;
            }
            else if (chosen=='*') {
                result=num1*num2;
            }
            else if (chosen=='/') 
            {
                if (num2!=0) 
                {
                    result=num1/num2;
                }
                else 
                {
                    result=0;
                }
                
            
            }

            System.out.println("Final Result is "+ result);
        }
        
        
    }
}   