import java.util.Scanner;
public class Cinema{
	public static void main(String...args){
		Scanner input = new Scanner(System.in);
		
		char [][] array = new char[4][5];
		for(int row = 0; row < array.length; row++){
			for(int col = 0; col < array[row].length; col++){
				array[row][col] = 'O';
			}
		}
		System.out.println("Cinema Seating Chart");
		for(int row = 0; row < array.length; row++){
			for(int col = 0; col < array[row].length; col++){
				System.out.print(array[row][col] + " ");
			}
			System.out.println();
		}
		System.out.print("Enter row number: ");
		int rowInput = input.nextInt();
		
		System.out.print("Enter seat number: ");
		int colInput = input.nextInt();
 		
		int rowIndex = rowInput - 1;
		int colIndex = colInput - 1;
		
		if(rowIndex >= 0 && rowIndex < 4 && colIndex >= 0 && colIndex < 5){
			array[rowIndex][colIndex] = 'X';
			
			System.out.println();
			System.out.println("Updated Seating Chart: ");
			for(int row = 0; row < array.length; row++){
				for(int col = 0; col < array[row].length; col++){
					System.out.print(array[row][col] + " ");
				}
				System.out.println();
		}
	}
	else{
		System.out.print("Invalid input");
	}
}
}
