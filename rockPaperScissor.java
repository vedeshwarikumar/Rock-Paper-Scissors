import java.util.Random;
import java.util.Scanner;

class RockPaperScissor{
	public static void main(String [] args){
		Random random = new Random();
		Scanner sc = new Scanner(System.in);

		String [] choices = {"rock","paper","scissor"};
		int userScore = 0;
		int computerScore = 0;

		System.out.println("=================================");
		System.out.println("      ROCK PAPER SCISSOR GAME    ");
		System.out.println("=================================");

			while(true){
			System.out.println("Choose:");
			System.out.println("1.Rock");
			System.out.println("2.Paper");
			System.out.println("3.Scissor");
			System.out.println("4.Exit");


			System.out.println("Enter your choice:");
			int choice = sc.nextInt();

			if(choice==4){
				if(userScore<=0 && computerScore<=0){
					System.out.println("Game Over!!!!");
					break;
				}
				else{
					System.out.println("Game Over!!!!");
					System.out.println("====Final Score====");
					System.out.println("UserScore:"+userScore);
					System.out.println("ComputerScore:"+computerScore);
				}
			}

			if(choice<1 || choice>3){
				System.out.println("Invalid Choice.Try again!!!");
				continue;
			}

			String userChoice = choices[choice-1];
			String computerChoice = choices[random.nextInt(3)];

			System.out.println("You chose:"+userChoice);
			System.out.println("Computer Chose:"+computerChoice);

			if(userChoice.equals(computerChoice)){
				System.out.println("It's a tie!!");
			}else if((userChoice.equals("rock")&&computerChoice.equals("Scissor"))||
					(userChoice.equals("paper")&&computerChoice.equals("rock"))||
					(userChoice.equals("scissor")&&computerChoice.equals("paper"))){
				System.out.println("You win");
				userScore++;
			}
			else{
				System.out.println("Computer won");
				computerScore++;
			}

		}
		sc.close();

	}
}