/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    
// Keep game looping until user quits
    boolean play = true;
    while (play)
    {


//Ask user what they want to do
		System.out.print("Enter command: "); 
		String line = in.nextLine().trim().toLowerCase();


//If user wants to move right, left, up, or down
		if (line.equals("right") || line.equals("r"))
		{	
			game.movePlayer(m, 0);
		}

		else if (line.equals("left") || line.equals("l"))
		{	
			game.movePlayer(-m, 0);
		}
		
		else if (line.equals("up") || line.equals("u"))
		{	
			game.movePlayer(0, -m);
		}
		
		else if (line.equals("down") || line.equals("d"))
		{	
			game.movePlayer(0, m);
		}


//If user wants to jump right, left, up, or down
    else if (line.equals("jump") || line.equals("jr"))
		{	
			game.movePlayer(2 * m, 0);
		}
    else if (line.equals("jumpleft") || line.equals("jl"))
		{	
			game.movePlayer(-2 * m, 0);
		}
    else if (line.equals("jumpup") || line.equals("ju"))
		{	
			game.movePlayer(0, -2 * m);
		}
    else if (line.equals("jumpdown") || line.equals("jd"))
		{	
			game.movePlayer(0, 2 * m);
		}


//If user wants to pick up prize
		else if (line.equals("pickup") || line.equals("p"))
		{
			score = score + game.pickupPrize();
		}


//If user needs help
    else if (line.equals("help") || line.equals("?"))
    {
      System.out.println("Valid commands: ");
    // didnt learn for loops >:(
      System.out.println("right, left, up, down, r, l, u, d, jump, jr, jumpleft, jl, jumpup, ju, jumpdown, jd, pickup, p, quit, q, replay, help, ?");
    }


//If user wants to replay
    else if (line.equals("replay"))
    {
      System.out.println("Steps: " + game.getSteps());
      System.out.println("Score: " + score);
      game.replay();
    }


//If user wants to quit
    else if (line.equals("quit") || line.equals("q"))
    {
      play = false;
    }

//Invalid command?
    else
    {
      System.out.println("Invalid command has been entered, you have been penalized.");
      System.out.println("For a list of valid commands, type 'help' or '?'.");
      score -= 5;
    }


//Check if the space is a trap
		if (game.isTrap(px, py))
		{
			score = score + game.springTrap(px, py);
		}
		
    }


    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
