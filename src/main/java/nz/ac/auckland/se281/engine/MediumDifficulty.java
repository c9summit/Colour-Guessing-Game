package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

// Utilises random and avoid last strategy

public class MediumDifficulty implements AiStrategy {
  private String aiColour1;
  private String aiColourGuess;
  private Colour userPastColour;

  private Strategies strategy;

  public MediumDifficulty() {
    this.strategy = new Random();
  }

  public void setPastColour(Colour userPastColour) {
    this.userPastColour = userPastColour;
    if (strategy instanceof AvoidLast) {
      ((AvoidLast) strategy).setUserPastColour(this.userPastColour);
    }
  }

  public void setStrategy(Strategies strategy) {
    this.strategy = strategy;
  }

  public void getColours() {
    String aiColoursTemp = strategy.selectColour();
    String[] inputColours = aiColoursTemp.split(" ");
    this.aiColour1 = inputColours[0];
    this.aiColourGuess = inputColours[1];
  }

  @Override
  public void printInfo() {
    getColours();
    printAiMove();
  }

  @Override
  public String getAiColours() {
    String aiColours = aiColour1 + " " + aiColourGuess;
    return aiColours;
  }

  @Override
  public void printAiMove() {
    MessageCli.PRINT_INFO_MOVE.printMessage("HAL-9000", aiColour1, aiColourGuess);
  }
}
