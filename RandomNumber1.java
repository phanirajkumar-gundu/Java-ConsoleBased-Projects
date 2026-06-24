package ConsoleProjects;

import java.util.Random;
import java.util.Scanner;

public class RandomNumber1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		char choice;

		do {

			int randomNumber = random.nextInt(100) + 1;

			System.out.println("================================");
			System.out.println("Guess The Number Game");
			System.out.println("Random number is between 1 and 100");
			System.out.println("You have only 5 chances");
			System.out.println("================================");

			boolean win = false;

			for (int chance = 1; chance <= 5; chance++) {

				System.out.print("Enter your guess: ");
				int guess = sc.nextInt();

				if (guess == randomNumber) {
					System.out.println("Congratulations You Win the Game");
					win = true;
					break;
				} else if (guess > randomNumber) {
					System.out.println(" Try Lower Number.");
				} else {
					System.out.println(" Try Higher Number.");
				}

				System.out.println("Remaining Chances: " + (5 - chance));
			}

			if (!win) {
				System.out.println("You Lost");
				System.out.println("Correct Number was: " + randomNumber);
			}

			System.out.print("Do you want to play again? (Y/N): ");
			choice = sc.next().charAt(0);

		} while (choice == 'Y' || choice == 'y');

		System.out.println("Thank You For Playing!");

		sc.close();
	}
}
