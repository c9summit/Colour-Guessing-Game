package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;

// Utilises random strategy

public class EasyDifficulty implements AiStrategy {
  private String AiColour1;
  private String AiColourGuess;

  private Strategies randomStrategy;

  public EasyDifficulty() {
    this.randomStrategy = new Random();
  }

  @Override
  public void printInfo() {
    String AiColoursTemp = randomStrategy.selectColour();
    String[] inputColours = AiColoursTemp.split(" ");
    this.AiColour1 = inputColours[0];
    this.AiColourGuess = inputColours[1];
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
