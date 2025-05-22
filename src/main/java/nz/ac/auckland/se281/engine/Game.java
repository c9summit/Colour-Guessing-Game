package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private int numRounds;
  private String playerName;
  private int roundNum = 1;
  private String difficulty;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Set number of rounds
    this.numRounds = numRounds;
    // Print welcome message
    this.playerName = options[0];
    this.difficulty = difficulty.name();
    MessageCli.WELCOME_PLAYER.printMessage(playerName);
  }

  public void play() {
    // Track rounds of game
    MessageCli.START_ROUND.printMessage(roundNum, numRounds);
    // Add limit to roundNum

    while (true) {
      // Prompt for colours
      MessageCli.ASK_HUMAN_INPUT.printMessage();
      String input = Utils.scanner.nextLine();

      // Check if valid input
      String[] inputColours = input.split(" ");
      boolean valid = false;

      if ((inputColours.length != 2)
          || (Colour.fromInput(inputColours[0]) == null)
          || (Colour.fromInput(inputColours[1]) == null)) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
      } else {
        valid = true;
      }

      if (valid) {

        // Pick AI colour and print if easy difficulity
        if (difficulty.toLowerCase().equals("easy")) {
          EasyDifficulty easy = new EasyDifficulty();
          easy.printInfo();
        }

        // Confirm action of player
        Colour colourTemp1 = Colour.fromInput(inputColours[0]);
        String colour1 = colourTemp1.name();

        Colour colourTemp2 = Colour.fromInput(inputColours[1]);
        String colour2 = colourTemp2.name();
        MessageCli.PRINT_INFO_MOVE.printMessage(playerName, colour1, colour2);

        // Check if power colour round
        if ((roundNum) % 3 == 0) {
          // Select power colour
          Colour powerColourTemp = Colour.getRandomColourForPowerColour();
          String powerColour = powerColourTemp.name();
          MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
        }
        // increment round number
        roundNum++;
        break;
      }
    }
  }

  public void showStats() {}
}
