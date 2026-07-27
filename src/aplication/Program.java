package aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Program {

	void main() throws ParseException {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		IO.println("Enter cliente data:");
		IO.print("Name: ");
		String clientName = sc.nextLine();
		IO.print("Email: ");
		String email = sc.nextLine();
		IO.print("Birth date (DD/MM/YYYY):");
		Date birthDate = sdf.parse(sc.next());
		
		Client client = new Client(clientName, email, birthDate);
		
		IO.println("Enter order data:");
		IO.print("Status: ");
		OrderStatus status = OrderStatus.valueOf(sc.next());
		
		Order order = new Order(new Date(), status, client);
		
		
		IO.print("How many items to this order? ");
		int n = sc.nextInt();
		for (int i=1; i<=n; i++) {
			IO.println("Enter #"+ i +" item data:");
			IO.print("Product name: ");
			sc.nextLine();
			String nameProduct = sc.nextLine();
			IO.print("Product price: ");
			Double price = sc.nextDouble();
			IO.print("Quantity: ");
			int quantity = sc.nextInt();
			
			Product p = new Product(nameProduct, price);
			
			OrderItem it = new OrderItem(quantity, price, p);
			
			order.addItem(it);
		}
			
		IO.println();
		IO.print(order);
		
		sc.close();
	}

}
