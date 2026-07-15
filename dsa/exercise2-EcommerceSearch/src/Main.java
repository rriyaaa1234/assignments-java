import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Unsorted array for Linear Search
        Product[] linearProducts = {
                new Product(104, "Watch", "Accessories"),
                new Product(101, "Laptop", "Electronics"),
                new Product(105, "Bag", "Fashion"),
                new Product(102, "Phone", "Electronics"),
                new Product(103, "Shoes", "Fashion")
        };

        // Sorted array for Binary Search
        Product[] binaryProducts = {
                new Product(101, "Laptop", "Electronics"),
                new Product(102, "Phone", "Electronics"),
                new Product(103, "Shoes", "Fashion"),
                new Product(104, "Watch", "Accessories"),
                new Product(105, "Bag", "Fashion")
        };

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product ID to search: ");
        int targetId = sc.nextInt();

        System.out.println("\n===== LINEAR SEARCH =====");

        Product linearResult = LinearSearch.search(linearProducts, targetId);

        if (linearResult != null) {
            linearResult.display();
        } else {
            System.out.println("Product not found.");
        }

        System.out.println("\n===== BINARY SEARCH =====");

        Product binaryResult = BinarySearch.search(binaryProducts, targetId);

        if (binaryResult != null) {
            binaryResult.display();
        } else {
            System.out.println("Product not found.");
        }

        sc.close();
    }
}
