package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private int numRounds;
  int roundNum = 1;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Set number of rounds
    this.numRounds = numRounds;
    // Print welcome message
    String playerName = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(playerName);
  }

  public void play() {
    // Track rounds of game
    MessageCli.START_ROUND.printMessage(roundNum, numRounds);
    roundNum++;
    // Add limit to roundNum

    // Prompt for colours
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    String input = Utils.scanner.nextLine();

    // Check if valid input
    if (Colour.fromInput(input) == null) {
      MessageCli.INVALID_HUMAN_INPUT.printMessage();
    }
  }

  public void showStats() {}
}
