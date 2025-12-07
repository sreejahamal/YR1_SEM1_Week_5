import java.util.Scanner;

/**
 * Write a description of class Question_8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_8
{
    public static void main(String args[]){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int mul;
        int num=sc.nextInt();
        
        for (int i=1; i<=10; i=i+1){
            
            mul=num*i;
            System.out.println(i+" "+num+" "+"X"+" "+"="+mul);
        }
        
    
        
    }
}