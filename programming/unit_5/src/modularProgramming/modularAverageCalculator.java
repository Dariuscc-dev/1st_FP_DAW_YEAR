package modularProgramming;
import java.util.Scanner;

public class modularAverageCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner keyboard = new Scanner(System.in);

		parseGrades(keyboard);
		
	}
	
	public static double [] parseGrades(Scanner keyboard) {
		double [] grades = new double [1000]; 
		for (int i=0; i < grades.length; i++) {
			
			double input;
			
			System.out.println("Insert grade nº " + i + " =");
			System.out.println("(Insert -1 when you´re done).");
			
			input = keyboard.nextDouble();

			if (input == -1) {
				break;
			}
			
			grades [i] = input;
		}
		return grades;
	}

}
