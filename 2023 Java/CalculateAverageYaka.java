import java.util.Scanner;
class CalculatingAverage
{  
public static void main(String[] args)  
{  
Scanner sc= new Scanner(System.in);   
System.out.print("Enter first number- ");  
int num1 = sc.nextInt();
System.out.print("Enter second number- ");  
int num2 = sc.nextInt();
System.out.print("Enter third number- ");  
int num3 = sc.nextInt();
int sum = num1 + num2 + num3;
float ave = (sum/3);
System.out.println("Total= " +sum);
System.out.printf("The average is " +ave);
}  
} 