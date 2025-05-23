package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

// Utilises random and avoid last strategy

public class MediumDifficulty implements AiStrategy {
  private String AiColour1;
  private String AiColourGuess;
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
    String AiColoursTemp = strategy.selectColour();
    String[] inputColours = AiColoursTemp.split(" ");
    this.AiColour1 = inputColours[0];
    this.AiColourGuess = inputColours[1];
  }

  @Override
  public void printInfo() {
    getColours();
    printAiMove();
  }

  @Override
  public String getAiColours() {
    String AiColours = AiColour1 + " " + AiColourGuess;
    return AiColours;
  }

  @Override
  public void printAiMove() {
    MessageCli.PRINT_INFO_MOVE.printMessage("HAL-9000", AiColour1, AiColourGuess);
  }
}
