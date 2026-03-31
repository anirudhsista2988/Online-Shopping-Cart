package DSATrimester2MainProject;

import java.util.Scanner;

class SLLNode {
    int productId;
    String productName;
    double price;
    SLLNode Next;
}

public class ShoppingCartSLL {

    static Scanner sc = new Scanner(System.in);

    static SLLNode Head = null;
    static SLLNode NewNode, CNode, DelNode;

    /* ================= COUNT NODES ================= */
    static int CountNodes() {
        int count = 0;
        CNode = Head;

        while (CNode != null) {
            count++;
            CNode = CNode.Next;
        }

        return count;
    }

    /* ================= ADD LAST ================= */
    static void AddLast() {

        NewNode = new SLLNode();

        System.out.println("Enter Product ID:");
        NewNode.productId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Product Name:");
        NewNode.productName = sc.nextLine();

        System.out.println("Enter Product Price:");
        NewNode.price = sc.nextDouble();

        NewNode.Next = null;

        if (Head == null)
            Head = NewNode;
        else {
            CNode = Head;
            while (CNode.Next != null)
                CNode = CNode.Next;

            CNode.Next = NewNode;
        }

        System.out.println("Product added to cart successfully.");
    }

    /* ================= DELETE MIDDLE (BY POSITION) ================= */
    static void DelMiddle() {

        if (Head == null) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("Enter item number to delete:");
        int N = sc.nextInt();

        if (N < 1 || N > CountNodes()) {
            System.out.println("Invalid item number.");
            return;
        }

        if (N == 1) {
            DelNode = Head;
            Head = Head.Next;
            System.out.println("Removed: " + DelNode.productName);
            DelNode.Next = null;
            DelNode = null;
            return;
        }

        CNode = Head;

        for (int i = 1; i < N - 1; i++)
            CNode = CNode.Next;

        DelNode = CNode.Next;
        CNode.Next = DelNode.Next;

        System.out.println("Removed: " + DelNode.productName);

        DelNode.Next = null;
        DelNode = null;
    }

    /* ================= DISPLAY ================= */
    static void Display() {

        if (Head == null) {
            System.out.println("Cart is empty.");
            return;
        }

        CNode = Head;
        double total = 0;
        int position = 1;

        System.out.println("\n===== YOUR CART =====");

        while (CNode != null) {
        	System.out.println(position + ". "+ CNode.productId + " | " + CNode.productName + " | ₹" + CNode.price);
            total = total + CNode.price;
            CNode = CNode.Next;
            position++;
        }

        System.out.println("Total Bill = ₹" + total);
    }

    /* ================= MAIN METHOD ================= */
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== SHOPPING CART MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Display Cart");
            System.out.println("4. Count Items");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    AddLast();
                    break;

                case 2:
                    DelMiddle();
                    break;

                case 3:
                    Display();
                    break;

                case 4:
                    System.out.println("Total items in cart: " + CountNodes());
                    break;

                case 5:
                    System.out.println("Thank you for shopping!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}