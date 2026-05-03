package application;
import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import enums.OrderStatus;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        List<OrderItem> itens = new ArrayList<>();

        System.out.println("Enter client data:");
        System.out.print("Name:");
        String name = sc.nextLine();
        System.out.print("Email:");
        String email = sc.next();
        System.out.print("Birth date (DD/MM/YYYY):");
        String date = sc.next();
        LocalDate birthDate = LocalDate.parse(date, dtf);

        Client client = new Client(name, email, birthDate);

        System.out.print("Enter order data:");
        String s = sc.next();

        System.out.print("How many items to this order:");
        int n = sc.nextInt();

        for (int i = 1; i <=n; i++) {
            System.out.printf("Enter #%d item data:\n", i);
            System.out.print("Product name:");
            String p = sc.next();
            System.out.print("Product price:");
            Double price = sc.nextDouble();
            System.out.print("Quantity:");
            int quantity = sc.nextInt();
            Product product = new Product(p, price);
            OrderItem item = new OrderItem(quantity, price, product);
            itens.add(item);
        }
        Order order = new Order(LocalDateTime.now(), OrderStatus.valueOf(s), client, itens);

        System.out.println(order.toString());



    sc.close();
    }
}
