import java.util.Scanner;

/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FixedDepositNIB 
{
    public static void main(String[] args) {
        Scanner val = new Scanner(System.in);
        
        double P;
        double AnnualRate;
        double MonthlyRate;
        int years;
        int months;
        double A;
        double feeRate;
        double fee;
        double FinalAmount;
        int i;

        while (true) {
            
            System.out.print("Principal: ");
            P=val.nextDouble();
            
            if (P==0) 
            break;

            System.out.print("Annual Rate : ");
            AnnualRate=val.nextDouble();

            System.out.print("Years: ");
            years=val.nextInt();
            
            if (years>5) years=5;
            months=years*12;

            A=P;
            i=0;
            MonthlyRate=(AnnualRate/100) / 12;
            
            while (i < months) 
            {
                A=A*(1 + MonthlyRate);
                i=i+1;
            }
            
            feeRate=0.005;
            fee=A*feeRate;
            FinalAmount=A-fee;

            System.out.print("Final: Rs."+ FinalAmount);

        }
    }
    
    
}   