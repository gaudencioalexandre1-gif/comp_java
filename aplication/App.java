package aplication;

import java.io.BufferedReader;

import java.io.InputStreamReader;

import java.io.IOException;

import java.time.LocalDate;

import java.time.LocalDateTime;

import java.time.format.DateTimeFormatter;

import entities.Client;

import entities.Order;

import entities.OrderItem;

import entities.OrderStatus;

import entities.Product;

public class App {

    public static void main(String []args)throws IOException {

        InputStreamReader ipr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(ipr);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
       
        System.out.println("Enter client data:");

        System.out.print("Name: ");
        String name = br.readLine();

        System.out.print("Email: ");
        String email = br.readLine();

        System.out.print("Birth date: ");
        LocalDate birthDate = LocalDate.parse(br.readLine(),dtf);

        Client client = new Client(name,email,birthDate);

        System.out.println("Enter order data: ");
        System.out.print("Status: ");
        
        String status = br.readLine();
        LocalDateTime moment = LocalDateTime.now();

        Order order = new Order(moment,OrderStatus.valueOf(status),client);

        System.out.print("How many items to this order? ");
        int N = Integer.parseInt(br.readLine());

        for(int i = 1; i <= N; i++){

            System.out.println("Enter #"+i+" item data: ");
            System.out.print("Product name: ");
            String productName = br.readLine();

            System.out.print("Product price: ");
            Double productPrice = Double.parseDouble(br.readLine());

            System.out.print("Quantity: ");
            Integer quantity = Integer.parseInt(br.readLine());
            
            Product product = new Product(productName,productPrice);
            OrderItem items = new OrderItem(quantity,productPrice,product);

            order.addItem(items);
        }
        System.out.println("");
        System.out.println("ORDER SUMMARY:");

        System.out.println("Order moment: "+moment.format(dtf1)+
        "\nOrder Status: "+status+
        "\nClient: "+order.getClient().toString());
        System.out.println(order);
        System.out.println("Total price: "+order.totalValue()+"mzn");
    }
}
