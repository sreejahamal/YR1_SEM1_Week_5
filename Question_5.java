
/**
 * Write a description of class Question_5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_5
{
    public static void main(String args[]){
        int next;
        String s="";
        for (int i=1; i<=5; i++){
            
            for (int j=5; j>=i; j--){
                
                System.out.print(" ");
                
            }
            
            for (int k=1; k<=i; k++){
                System.out.print(k);
                
            }
            
            System.out.println();
    
        }
    }
}