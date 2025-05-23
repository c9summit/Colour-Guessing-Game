package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public final String aiName = "HAL-9000";
  private int numRounds;
  private String playerName;
  private int roundNum;
  private String difficulty;
  private AiStrategy aiStrategy;
  private Colour userPastColour;
  private ArrayList<Colour> userPastColours;
  private Boolean aiPoint = false;
  private Boolean isGame = false;
  private int playerScore;
  private int aiScore;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Set number of rounds
    this.numRounds = numRounds;
    // Print welcome message
    this.playerName = options[0];
    this.difficulty = difficulty.name();
    this.aiStrategy = AiFactory.createAi(this.difficulty);
    this.userPastColours = new ArrayList<>();
    this.isGame = true;
    this.playerScore = 0;
    this.aiScore = 0;
    this.roundNum = 1;
    MessageCli.WELCOME_PLAYER.printMessage(playerName);
  }

  public void play() {
    // Check if new game has been created
    if (!(isGame)) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }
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
        // Use AI factory to pick create ai based on difficulty
        String aiColours = null;

        // Confirm action of player
        Colour colourTemp1 = Colour.fromInput(inputColours[0]);
        String colourPlayer = colourTemp1.name();

        // Depending on difficulty implement logic to change strategies
        if ((aiStrategy instanceof MediumDifficulty)) {
          if (roundNum == 2) {
            ((MediumDifficulty) aiStrategy).setStrategy(new AvoidLast());
          }
          if (roundNum != 1) {
            ((MediumDifficulty) aiStrategy).setPastColour(userPastColour);
          }
          aiStrategy.printInfo();
          aiColours = aiStrategy.getAiColours();
          this.userPastColour = colourTemp1;

        } else if ((aiStrategy instanceof HardDifficulty)) {
          if (roundNum < 3) {
            aiStrategy.printInfo();
            aiColours = aiStrategy.getAiColours();
            userPastColours.add(colourTemp1);
          } else if (roundNum == 3) {
            ((HardDifficulty) aiStrategy).setStrategy(new LeastUsed());
            ((HardDifficulty) aiStrategy).setPastColours(userPastColours);

            aiStrategy.printInfo();
            aiColours = aiStrategy.getAiColours();
            userPastColours.add(colourTemp1);
          } else {
            Strategies strategy = ((HardDifficulty) aiStrategy).getStrategy();
            if ((!aiPoint) && ((HardDifficulty) aiStrategy).whatStrategy(strategy)) {
              ((HardDifficulty) aiStrategy).setStrategy(new LeastUsed());
              ((HardDifficulty) aiStrategy).setPastColours(userPastColours);

              aiStrategy.printInfo();
              aiColours = aiStrategy.getAiColours();
              userPastColours.add(colourTemp1);
            } else if ((!aiPoint) && !(((HardDifficulty) aiStrategy).whatStrategy(strategy))) {
              ((HardDifficulty) aiStrategy).setStrategy(new AvoidLast());
              ((HardDifficulty) aiStrategy)
                  .setPastColour(userPastColours.get(userPastColours.size() - 1));

              aiStrategy.printInfo();
              aiColours = aiStrategy.getAiColours();
              userPastColours.add(colourTemp1);
            } else {
              ((HardDifficulty) aiStrategy)
                  .setPastColour(userPastColours.get(userPastColours.size() - 1));
              aiStrategy.printInfo();
              aiColours = aiStrategy.getAiColours();
              userPastColours.add(colourTemp1);
            }
          }
        } else {
          aiStrategy.printInfo();
          aiColours = aiStrategy.getAiColours();
        }

        // Pick user guess and print
        Colour colourTemp2 = Colour.fromInput(inputColours[1]);
        String colourPlayerGuess = colourTemp2.name();
        MessageCli.PRINT_INFO_MOVE.printMessage(playerName, colourPlayer, colourPlayerGuess);

        // Check if power colour round
        String powerColour = null;
        if ((roundNum) % 3 == 0) {
          // Select power colour
          Colour powerColourTemp = Colour.getRandomColourForPowerColour();
          powerColour = powerColourTemp.name();
          MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
        }

        // Get scores from round
        String[] aiColoursTemp = aiColours.split(" ");
        String aiColour = aiColoursTemp[0];
        String aiColourGuess = aiColoursTemp[1];
        int playerPoints = 0;
        int aiPoints = 0;

        if (colourPlayerGuess.equals(aiColour)) {
          playerPoints = 1;
          if (colourPlayerGuess.equals(powerColour)) {
            playerPoints = playerPoints + 2;
          }
          playerScore = playerScore + playerPoints;
        }

        if (aiColourGuess.equals(colourPlayer)) {
          aiPoints = 1;
          if (aiColourGuess.equals(powerColour)) {
            aiPoints = aiPoints + 2;
          }
          aiScore = aiScore + aiPoints;
        }

        // Print score
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(playerName, playerPoints);
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(aiName, aiPoints);

        // Alter aiPoint depending on if it scored or not
        if (aiPoints != 0) {
          aiPoint = true;
        } else {
          aiPoint = false;
        }

        // Check if no more rounds left and display stats
        if (roundNum == numRounds) {
          showStats();
          MessageCli.PRINT_END_GAME.printMessage();
          isGame = false;

          // Check who has more points and declare winner
          if (playerScore > aiScore) {
            MessageCli.PRINT_WINNER_GAME.printMessage(playerName);
          } else if (playerScore == aiScore) {
            MessageCli.PRINT_TIE_GAME.printMessage();
          } else {
            MessageCli.PRINT_WINNER_GAME.printMessage(aiName);
          }
        }

        // increment round number
        roundNum++;
        break;
      }
    }
  }

  public void showStats() {
    // Check if new game has been created
    if (!(isGame)) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }
    MessageCli.PRINT_PLAYER_POINTS.printMessage(playerName, playerScore);
    MessageCli.PRINT_PLAYER_POINTS.printMessage(aiName, aiScore);
  }
}
