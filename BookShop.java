import java.util.Scanner;

public class BookShop {
	// sample data
	static int[] orderIds = {1001, 1002, 1003, 1004};
	static String[] titles = {"Harry Potter", "Beauty and the Beast", "Cinderella", "Crash landing on you"};

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int option = 0;

		while(true) {
			System.out.println("=== Campus Bookshop Order Manager ===");
			System.out.println("1) Add order");
			System.out.println("2) Display all orders");
			System.out.println("3) Find order by ID");
			System.out.println("4) Find orders by title");
			System.out.println("5) Update quantity");
			System.out.println("6) Summary statistics");
			System.out.println("7) Exit");
			System.out.println(" ");
			
			System.out.print("Select option: ");
			
			if (input.hasNextInt()) {
				option = input.nextInt();
				input.nextLine();
			} else {
				System.out.println("Invalid input. Please enter a number.");
				System.out.println(); // spacing before showing menu again. 
				input.nextLine();
				delay();
				continue;
			}
			
//			System.out.println("Your option is: " + option);
			
			switch(option) {
				case 1: 
					System.out.println("Option 1 chosen (Add order).");
					break;
				case 2:
					System.out.println("Option 2 chosen (Displaying all orders).");
					break;
				case 3:
//					System.out.println("Option 3 chosen (Find order by ID).");
					findOrderById(input);
					break;
				case 4:
					System.out.println("Option 4 chosen (Find orders by title).");
					break;
				case 5:
					System.out.println("Option 5 chosen (Update quantity).");
					break;
				case 6:
					System.out.println("Option 6 chosen (Summary Statistics).");
					break;
				case 7:
					System.out.println("Existing program...");
					input.close();
					return;
				default:
					System.out.println("Invalid option. Try again.");
			}
			
			System.out.println(); // spacing before showing menu again.
			delay();
			
		}
	}
	
	// Case 3: find order by ID 
	public static void findOrderById(Scanner input) {
		System.out.print("Enter Order ID:");
		int id = input.nextInt();
		
		for (int i = 0; i < orderIds.length; i++) {
			if (orderIds[i] == id) {
				System.out.println("Found! OrderId: " + orderIds[i] + "| Title: " + titles[i]);
				return;
			}
		}
		System.out.println("Order ID is not found.");
	}
	
	public static void delay() {
		try {
			System.out.println("Back to menu option..");
			Thread.sleep(700);
		} catch (java.lang.InterruptedException iex) {
			System.out.println(iex);
		}
	}
	
}
