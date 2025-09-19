import java.util.Scanner;

public class BookShop {
	static final int MAX_ORDERS = 50;
	static int[] orderIds = new int[MAX_ORDERS];
	static String[] titles = new String[MAX_ORDERS];
	static int[] qtys = new int[MAX_ORDERS];
	static double[] unitPrices = new double[MAX_ORDERS];
    static int orderCount = 0;
    static int nextOrderId = 1001;
    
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
				continue;
			}
			

			switch(option) {
				case 1: 
					System.out.println("==> [Option 1] Add orders selected.");
					addOrder(input);
					System.out.println("----------------------------------");
					break;
				case 2:
					System.out.println("==> [Option 2] Display orders selected.");
					displayOrders(input);
					System.out.println("----------------------------------");
					break;
				case 3:
					System.out.println("==> [Option 3] Find orders by ID selected.");
					findOrderById(input);
					System.out.println("----------------------------------");
					break;
				case 4:
					System.out.println("==> [Option 4] Find orders by title selected.");
					findOrdersByTitle(input);
					System.out.println("----------------------------------");
					break;
				case 5:
					System.out.println("==> [Option 5] Update quantity selected.");
					System.out.println("----------------------------------");
					break;
				case 6:
					System.out.println("==> [Option 6] Summary Statistics.");
					System.out.println("----------------------------------");
					break;
				case 7:
					System.out.println("Existing program...");
					System.out.println("----------------------------------");
					input.close(); // to close the program. 
					return;
				default:
					System.out.println("Invalid option. Try again.");
			}
			
			System.out.println(); // spacing before showing menu again.
			
		}
	}
	
	// Case 1: Add order
		public static void addOrder(Scanner input) {
			if (orderCount >= MAX_ORDERS) {
				System.out.println("Order list is FULL. Cannot add more orders.");
				return;
				}
			
			System.out.print("Enter title:");
			String title = input.nextLine().trim();
			
			int qty;
			while(true) {
				System.out.print("Enter quantity:");
				qty = input.nextInt();
				if (qty > 0) break;
				System.out.println("Quantity must be between 1 and 20 only.");	
			}
			
			double unitPrice;
			while(true) {
				System.out.print("Enter unit price:");
				unitPrice = input.nextDouble();
				if (unitPrice > 0) break; 
				System.out.println("Unit price must be greater than 0.");
			}
			
			orderIds[orderCount] = nextOrderId++;
			titles[orderCount] = title;
			qtys[orderCount] = qty;
			unitPrices[orderCount] = unitPrice;
			
			orderCount++;
			System.out.println("Order added successfully!");
		}
	
	// Case 2: Display Orders 
	public static void displayOrders(Scanner input) {
		if(orderCount == 0) {
			System.out.println("No orders to display.");
			return;
		}
		
		System.out.println("\n--- Orders List ---");
		System.out.printf("%-8s | %-20s | %-8s | %-10s | %-10s\n", "OrderID", "Title", "Qty", "UnitPrice", "Total");
		System.out.println("-------------------------------------------------------------------");
		
		double grandTotal = 0;
		for(int i = 0; i < orderCount; i++) {
			double total = qtys[i] * unitPrices[i];
			System.out.printf("%-8d | %-20s | %-8d | %-10.2f | %-10.2f\n", orderIds[i], titles[i], qtys[i],  unitPrices[i], total);
			grandTotal += total;
		}
		
		System.out.println("-------------------------------------------------------------------");
        System.out.printf("Total Orders: %d\n", orderCount);
        System.out.printf("Grand Total: %.2f\n", grandTotal);
		
	}
	// Case 3: find order by ID 
	public static void findOrderById(Scanner input) {
		System.out.print("Enter Order ID:");
		int id = input.nextInt();
		
		for (int i = 0; i < orderCount; i++) {
			if (orderIds[i] == id) {
				System.out.println("Found! OrderId: " + orderIds[i] + "| Title: " + titles[i]);
				return;
			}
		}
		System.out.println("Order ID is not found.");
	}
	
	
		
	// Case 4: Find orders by title (case-insensitive substring search)
	public static void findOrdersByTitle(Scanner input) {
		System.out.print("Enter title keyword to search: ");
		String keyword = input.nextLine().toLowerCase();
		
		boolean found = false;
		for (int i = 0; i < titles.length; i++) {
			if (titles[i].toLowerCase().contains(keyword)) {
				System.out.println("Match Found! OrderId: " + orderIds[i] + " | Title: " + titles[i]);
				found = true;
				}
			}
		if (!found) {
			System.out.println("No orders match the given title keyword.");
			}
		}
	// Case 5: Quantity update 
	// Case 6: Summary statistics
}

