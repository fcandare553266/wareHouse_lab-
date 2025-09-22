package CCE;

import java.util.ArrayDeque;
import java.util.Scanner;
	
	 class Item {
		 private String code;
		 private String name;
		 private int quantity;
		 
		 public Item (String code,String name,int quantity) {
			 this.code=code;
			 this.name=name;
			 this.quantity =quantity;
			
			 }
		 public String toString() {
			 return code + "|"+ name +"|"+quantity;
			 
		 }
		 
	 }
	 class Truck {
		private static ArrayDeque<Item> truckQueue;
		private String plate;
		 private String driver;
		 
		 public Truck (String plate, String driver) {
			 this.plate=plate;
			 this.driver=driver;
			 
		 }
		 public String toString() {
			 return plate + "|"+ driver;
			 
		 }
		 public class warehouse {


				
					public static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
					public static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
					public static Scanner cons = new Scanner (System.in);
					
					
					public static void main(String[] args) {
					int choice;
					String choice2;
					
					System.out.println("[1] - store item");
					System.out.println("[2] - View stack");
					System.out.println("[3] - Register truck");
					System.out.println("[4] - View trucks");
					System.out.println("[5] - Load truck");
					System.out.println("Enter choice: ");
					choice = cons.nextInt();
					do {
						
						switch(choice) {
						case 1: storeItem(); break;
						case 2: viewWarehouseStack(); break;
						case 3: registerTruck(); break;
						case 4: viewWaitingTrucks(); break;
						case 5: loadNextTruck(); break;
						case 0: System.out.println("Exiting..."); break;
						}
						System.out.println("Do you want to continue? [y/n]");
						choice2=cons.next();
						} while(choice2 != "n");
					return;
						}

				public static void storeItem() {
					System.out.println("Enter Item code: ");
					String code = cons.nextLine();
					System.out.println("Enter name: ");
					String name= cons.nextLine();
					System.out.println("Enter quantity");
					int quantity = cons.nextInt();
					
					Item t = new Item(code, name, quantity);
					warehouseStack.push(t);
					System.out.println(t);
					
				}

				public static void viewWarehouseStack() {
				if (warehouseStack.isEmpty()) {
					System.out.println("No Existing Items");
					
				}else {
					System.out.println("TOP →");
					for (Item t: warehouseStack) {
					System.out.println(t);
					}
					System.out.println("← BOTTOM");
				}
					}
					
				}

				public static void registerTruck() {
					Scanner cons = null;
					System.out.println("Enter plate: ");
					String plate= cons.nextLine();
					System.out.println("Enter driver: ");
					String driver= cons.nextLine();
					
					Truck tr =new Truck(plate, driver);
					truckQueue.offer(tr);
					System.out.println(tr);
					
				}

				private static void viewWaitingTrucks() {
					if (truckQueue.isEmpty()) {
						System.out.println("No waiting trucks");
						
					}
				}

				private static void loadNextTruck() {
					// TODO Auto-generated method stub
					
				}

					
				
	 }
	
	
 
	


