
/**
 * Write a description of class Question_3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_3
{
    public static void main(String args[]){
        
        int i=1;
        int square=0;
        int sum=0;
        do{
            square=i*i;
            sum = sum + square;
            i = i + 1;
            
        }while(i<=10);
        
        System.out.println("The sum of the squares of the first 10 natural numbers is:" + sum);
    }
}