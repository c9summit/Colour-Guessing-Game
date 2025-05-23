package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

// Utilises random, avoid last and least used strategy

public class HardDifficulty implements AiStrategy {
  private String AiColour1;
  private String AiColourGuess;
  private Colour userPastColour;
  private ArrayList<Colour> userPastColours;

  private Strategies strategy;

  public HardDifficulty() {
    this.strategy = new Random();
  }

  public Boolean whatStrategy(Strategies strategy) {
    if (strategy instanceof AvoidLast) {
      return true;
    }
    return false;
  }

  public Strategies getStrategy() {
    return this.strategy;
  }

  public void setPastColours(ArrayList<Colour> userPastColours) {
    this.userPastColours = userPastColours;
    ((LeastUsed) strategy).setUserPastColours(this.userPastColours);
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
