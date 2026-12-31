import java.util.Scanner;

class Seller {
    String ID;
    String Name;
    String Location;
    String Product;
    double unit_price;
    int number_of_units;
}

public class TestSeller
 {
    public static void main(String[] args)
     {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter the details of the seller.");
        Seller seller = new Seller();

        System.out.print("ID: ");
        seller.ID = scanner.nextLine();

        System.out.print("Name: ");
        seller.Name = scanner.nextLine();

        System.out.print("Location: ");
        seller.Location = scanner.nextLine();

        System.out.print("Product: ");
        seller.Product = scanner.nextLine();

        System.out.print("Price: R");
        seller.unit_price = scanner.nextDouble();

        System.out.print("Units: ");
        seller.number_of_units = scanner.nextInt();

        System.out.println("The seller has been successfully created:");
        System.out.println("ID of the seller: " + seller.ID);
        System.out.println("Name of the seller: " + seller.Name);
        System.out.println("Location of the seller: " + seller.Location);
        System.out.println("The product to sell: " + seller.Product);
        System.out.println("Product unit price: R" + seller.unit_price);
        System.out.println("The number of available units: " + seller.number_of_units);

        scanner.close();
    }
}
