import java.util.*;
public class armstrong {
    public static void main(String[] args) {
        System.out.print("Please Enter a 3 digit number to check it is Armsrtong or not : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        if (n<100 || n>999){
            System.out.println("Enter a valid number within the range of 100 - 999");
        }
        else{
            int originaln=n;
            int sum=0;

            while (n>0){
                int digit=n%10;
                sum = sum + (digit*digit*digit);
                n=n/10;
            }

            if (sum == originaln)
                System.out.println(originaln+" is a Armstrong Number ");
            
            else
                System.out.println(originaln+" Not an Armstrong number");
            
        }
        sc.close();

    }
    
}
