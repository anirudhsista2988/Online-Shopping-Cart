package DSATrimester2MainProject;
import java.util.*;

public class DSATrimester2Updated{

    static Scanner sc = new Scanner(System.in);

    /* ========= INPUT PRODUCTS ========= */
    static void inputProducts(int n, int[] id, String[] name,
                              String[] category, double[] price,
                              int[] stock, double[] discount) {

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for product " + (i + 1));

            System.out.print("ID: ");
            id[i] = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            name[i] = sc.nextLine();

            System.out.print("Category: ");
            category[i] = sc.nextLine();

            System.out.print("Price: ");
            price[i] = sc.nextDouble();

            System.out.print("Stock: ");
            stock[i] = sc.nextInt();

            System.out.print("Discount %: ");
            discount[i] = sc.nextDouble();
        }
    }

    /* ========= DISPLAY PRODUCTS ========= */
    static void displayProducts(int n, int[] id, String[] name,
                                String[] category, double[] price,
                                int[] stock, double[] discount) {

        System.out.println("\nProduct List:");
        for (int i = 0; i < n; i++) {

            System.out.print(id[i] + " | " + name[i] + " | " +
                    category[i] + " | ₹" + price[i] +
                    " | Stock:" + stock[i] +
                    " | Discount:" + discount[i] + "%");

            if (stock[i] < 3)
                System.out.print("  ⚠ Low Stock");

            System.out.println();
        }
    }

    /* ========= SEARCH PRODUCT BY NAME ========= */
    static void searchProduct(int n, String[] name, double[] price) {

        sc.nextLine();
        System.out.print("Enter product name: ");
        String search = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (name[i].equalsIgnoreCase(search)) {
                System.out.println("Found → " + name[i] + " ₹" + price[i]);
                found = true;
            }
        }

        if (!found)
            System.out.println("Product not found");
    }

    /* ========= SEARCH BY PRICE RANGE ========= */
    static void searchByPrice(int n, String[] name, double[] price) {

        System.out.print("Enter Minimum Price: ");
        double min = sc.nextDouble();

        System.out.print("Enter Maximum Price: ");
        double max = sc.nextDouble();

        for (int i = 0; i < n; i++) {
            if (price[i] >= min && price[i] <= max) {
                System.out.println(name[i] + " ₹" + price[i]);
            }
        }
    }

    /* ========= SORT PRODUCTS BY PRICE ========= */
    static void sortProducts(int n, int[] id, String[] name,
                             String[] category, double[] price,
                             int[] stock, double[] discount) {

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (price[j] > price[j + 1]) {

                    double tempPrice = price[j];
                    price[j] = price[j + 1];
                    price[j + 1] = tempPrice;

                    String tempName = name[j];
                    name[j] = name[j + 1];
                    name[j + 1] = tempName;

                    int tempId = id[j];
                    id[j] = id[j + 1];
                    id[j + 1] = tempId;

                    String tempCat = category[j];
                    category[j] = category[j + 1];
                    category[j + 1] = tempCat;

                    int tempStock = stock[j];
                    stock[j] = stock[j + 1];
                    stock[j + 1] = tempStock;

                    double tempDis = discount[j];
                    discount[j] = discount[j + 1];
                    discount[j + 1] = tempDis;
                }
            }
        }

        System.out.println("Products sorted by price!");
    }

    /* ========= ADD TO CART ========= */
    static int addToCart(int n, int[] id, int[] stock,
                         int[] cartId, int cartCount) {

        System.out.print("Enter Product ID to add to cart: ");
        int buyId = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (id[i] == buyId) {

                if (stock[i] > 0) {
                    cartId[cartCount] = buyId;
                    stock[i]--;
                    System.out.println("Product added to cart!");
                    return cartCount + 1;
                } else {
                    System.out.println("Out of stock!");
                    return cartCount;
                }
            }
        }

        System.out.println("Invalid Product ID");
        return cartCount;
    }

    /* ========= CHECKOUT ========= */
    static double checkout(int cartCount, int[] cartId,
                           int n, int[] id, String[] name,
                           double[] price, double[] discount) {

        double total = 0;

        for (int c = 0; c < cartCount; c++) {
            for (int i = 0; i < n; i++) {
                if (cartId[c] == id[i]) {

                    double finalPrice =
                            price[i] - (price[i] * discount[i] / 100);

                    total += finalPrice;
                    System.out.println(name[i] + " = ₹" + finalPrice);
                }
            }
        }

        /* ===== Coupon System ===== */
        System.out.print("Enter Coupon Code (or NONE): ");
        String code = sc.next();

        if (code.equalsIgnoreCase("SAVE10")) {
            total *= 0.9;
            System.out.println("10% Discount Applied!");
        } else if (code.equalsIgnoreCase("SAVE20")) {
            total *= 0.8;
            System.out.println("20% Discount Applied!");
        } else {
            System.out.println("No Coupon Applied.");
        }

        return total;
    }

    /* ========= MAIN ========= */
    public static void main(String[] args) {

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        int[] id = new int[n];
        String[] name = new String[n];
        String[] category = new String[n];
        double[] price = new double[n];
        int[] stock = new int[n];
        double[] discount = new double[n];

        int[] cartId = new int[n];
        int cartCount = 0;

        inputProducts(n, id, name, category, price, stock, discount);

        double totalBill = 0;

        while (true) {

            System.out.println("\n===== ONLINE SHOP MENU =====");
            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Sort by Price");
            System.out.println("4. Add to Cart");
            System.out.println("5. Search by Price Range");
            System.out.println("6. Checkout");
            System.out.println("7. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayProducts(n, id, name, category, price, stock, discount);
                    break;

                case 2:
                    searchProduct(n, name, price);
                    break;

                case 3:
                    sortProducts(n, id, name, category, price, stock, discount);
                    break;

                case 4:
                    cartCount = addToCart(n, id, stock, cartId, cartCount);
                    break;

                case 5:
                    searchByPrice(n, name, price);
                    break;

                case 6:
                    totalBill = checkout(cartCount, cartId,
                            n, id, name, price, discount);

                    System.out.println("\nTotal Bill = ₹" + totalBill);
                    System.out.println("Thank you for shopping!");
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}