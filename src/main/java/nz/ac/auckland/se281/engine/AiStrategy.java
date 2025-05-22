package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;

public abstract class AiStrategy {
  String AiColour1;
  String AiColourGuess;

  public abstract void selectColour();

  public void printAiMove() {
    MessageCli.PRINT_INFO_MOVE.printMessage("HAL-9000", AiColour1, AiColourGuess);
  }

  public String getAiColours() {
    String AiColours = AiColour1 + " " + AiColourGuess;
    return AiColours;
  }
}
