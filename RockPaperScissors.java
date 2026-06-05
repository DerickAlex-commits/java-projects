/*
 * [CNetPay].java
 * Author:  [Derick Alex] 
 * Submission Date:  [10/01/2025]
 *
 * [Purpose: A CODE TO CREATE A ROCK,PAPER,SCISSORS GAME ]
 *
 * Statement of Academic Honesty:
 *
 * The following code represents my own work. I have neither 
 * received nor given inappropriate assistance. I have not copied 
 * or modified code from any source other than the course webpage 
 * or the course textbook. I recognize that any unauthorized 
 * assistance or plagiarism will be handled in accordance with 
 * the University of Georgia's Academic Honesty Policy and the 
 * policies of this course. I recognize that my work is based 
 * on an assignment created by the School of Computing 
 * at the University of Georgia. Any publishing or
 * posting of source code for this assignment is strictly 
 * prohibited unless you have written consent from the 
 * School of Computing at the University of Georgia.  
 */


import java.util.Scanner;

public class RockPaperScissors {

	public static void main(String[] args) {
		 
		/**for (int i = 0; i < 7; i++) {
			//String computerMove = ComputerOpponent.getMove();
			System.out.println(computerMove);
			*/
		
		int userScore = 0;
		int computerScore = 0;
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Points to win:");
		int pointsToWin = scan.nextInt();
		scan.nextLine();
		
		while ((userScore < pointsToWin) && (computerScore < pointsToWin)){
			
			
			System.out.println("Rock, paper, or scissors?");
			String userinput = scan.nextLine();
			
			if (userinput.equalsIgnoreCase("rock")|| userinput.equalsIgnoreCase("paper")|| userinput.equalsIgnoreCase("scissors")){
		
		
				String computerMove = ComputerOpponent.getMove();
			
				if (userinput.equalsIgnoreCase(computerMove)){
					userScore += 0;
					computerScore += 0;
				
				
					System.out.printf(", so it's a tie. (%d-%d)\n",userScore,computerScore);
				
				
				}else if (
						(userinput.equalsIgnoreCase("rock") && computerMove.equals("scissors")) ||
						(userinput.equalsIgnoreCase("paper") && computerMove.equals("rock")) ||
						(userinput.equalsIgnoreCase("scissors") && computerMove.equals("paper"))
						) {userScore += 1;
						computerScore += 0;
						System.out.printf(", so you win! (%d-%d)\n",userScore,computerScore);
				}else {
					userScore += 0;
					computerScore += 1;
					System.out.printf(", so you lose (%d-%d)\n",userScore,computerScore);
				
				}
			}
		
		}
		if (userScore == pointsToWin) {
		    System.out.println("Congratulations! You won!");
		} else {
		    System.out.println("Sorry, you lost. Better luck next time!");
		}
			

			
		}
		
	}
