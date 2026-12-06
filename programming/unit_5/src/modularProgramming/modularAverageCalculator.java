package modularProgramming;

import java.util.Scanner;
import java.util.Arrays;

public class modularAverageCalculator {

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);

		double[] grades = parseGrades(keyboard);
		double[] failedGrades = failedGrades(grades);
		double[] passedGrades = passedGrades(grades);

		double averageOfPassed = averageOfPassed(passedGrades);
		double averageOfFailed = averageOfFailed(failedGrades);

		System.out.println("The average of the failed grades is = " + averageOfFailed + " and the average of passed grades is = " + averageOfPassed);
	}

	public static double[] parseGrades(Scanner keyboard) {
		double[] tempGrades = new double[1000];
		int count = 0;

		for (int i = 0; i < tempGrades.length; i++) {
			System.out.println("Insert grade nº " + (i + 1) + " =");
			System.out.println("(Insert -1 when you're done).");

			double input = keyboard.nextDouble();

			if (input == -1) {
				break;
			}

			tempGrades[i] = input;
			count++;
		}

		return Arrays.copyOf(tempGrades, count);
	}

	public static double[] failedGrades(double[] grades) {
		double[] tempFailed = new double[grades.length];
		int count = 0;

		for (int i = 0; i < grades.length; i++) {
			if (grades[i] < 5) {
				tempFailed[count] = grades[i];
				count++;
			}
		}

		return Arrays.copyOf(tempFailed, count);
	}

	public static double[] passedGrades(double[] grades) {
		double[] tempPassed = new double[grades.length];
		int count = 0;

		for (int i = 0; i < grades.length; i++) {
			if (grades[i] >= 5) {
				tempPassed[count] = grades[i];
				count++;
			}
		}

		return Arrays.copyOf(tempPassed, count);
	}

	public static double averageOfPassed(double[] grades) {
		if (grades.length == 0) {
			return 0;
		}

		double sum = 0;
		for (int i = 0; i < grades.length; i++) {
			sum = grades[i] + sum;
		}
		return sum / grades.length;
	}

	public static double averageOfFailed(double[] grades) {
		if (grades.length == 0) {
			return 0;
		}

		double sum = 0;
		for (int i = 0; i < grades.length; i++) {
			sum = grades[i] + sum;
		}
		return sum / grades.length;
	}
}