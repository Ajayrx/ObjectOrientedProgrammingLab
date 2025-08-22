import java.util.*;
public class areaandperimeter {
    public static void main(String[] args) {
  
        System.out.println("Area and Perimeter of Rectangele");
        System.out.print("Enter the Length : ");
        Scanner sc=new Scanner(System.in);
        double l=sc.nextDouble();
        System.out.print("Enter the Breadth : ");
        double b=sc.nextDouble();

        double area=l*b;
        double Perimeter=2*(l+b);

        System.out.println("\nResults:");
        System.out.println("Area of Rectangle : "+area);
        System.out.println("Perimeter of Rectangle : "+Perimeter);
        sc.close();
    }
    
}
