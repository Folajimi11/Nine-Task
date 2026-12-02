import java.util.Scanner;
	public class ContatctManagementSystem{
		public static void main(String...args){
			Scanner input = new Scanner(System.in);
			String [][] contact = new String[3][3];
			contact[0][0] = "Ada Okafor";
			contact[0][1] = "08031234567";
			contact[0][2] = "ada@example.com";
			
			contact[1][0] = "Chidi Eze";
			contact[1][1] = "08059876543";
			contact[1][2] = "chidi@example.com";
			
			contact[2][0] = "Amaka Bello";
			contact[2][1] = "08123456789";
			contact[2][2] = "amaka@example.com";
			
			String contactTitle = """
				===========================
				CONTACT MANAGEMENT 
				===========================
				""";	
			String contactBody = """
				-------------------------
				CONTACT DETAILS
				-------------------------
				""";
			contactMenu:
			while(true){
			System.out.println(contactTitle);
			for(int row = 0; row < contact.length; row++){
				System.out.println((row + 1) + ". " + contact[row][0]);
			}
			System.out.println("0. Back");
		
			System.out.print("Select an option: ");
			int userPrompt = input.nextInt();
			
			switch(userPrompt){
				case 0 -> {
					continue contactMenu;
				}
				case 1 -> {
				System.out.println(contactBody);
					String Okafor = """
						Name:	Ada Okafor
						Phone:	08031234567 
						Email:	ada@example.com 
						""";
					System.out.print(Okafor);
				}
				case 2 -> {
				System.out.println(contactBody);
					String Chidi = """
						Name:	Chidi Eze
						Phone:	08059876543
						Email:	chidi@example.com
						""";
					System.out.print(Chidi);
				}
				case 3 -> {
				System.out.println(contactBody);
					String Amaka = """
						Name:	Amaka Bello 
						Phone:	08123456789 
						Email:	amaka@example.com 
						""";
						System.out.print(Amaka);
				}
				default -> {
					System.out.println("Invalid-Input");
										
				}
			}
		}
		}
	}
