package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;

// Utilises random strategy

public class EasyDifficulty implements AiStrategy {
  private String aiColour1;
  private String aiColourGuess;

  private Strategies randomStrategy;

  public EasyDifficulty() {
    this.randomStrategy = new Random();
  }

  @Override
  public void printInfo() {
    String aiColoursTemp = randomStrategy.selectColour();
    String[] inputColours = aiColoursTemp.split(" ");
    this.aiColour1 = inputColours[0];
    this.aiColourGuess = inputColours[1];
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
