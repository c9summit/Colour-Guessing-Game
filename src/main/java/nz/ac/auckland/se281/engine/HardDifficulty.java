package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

// Utilises random, avoid last and least used strategy

public class HardDifficulty implements AiStrategy {
  String AiColour1;
  String AiColourGuess;

  public void selectColour() {
    Colour AiColour1Temp = Colour.getRandomColourForAi();
    this.AiColour1 = AiColour1Temp.name();

    Colour AiColourGuessTemp = Colour.getRandomColourForAi();
    this.AiColourGuess = AiColourGuessTemp.name();
  }

  public void printInfo() {
    selectColour();
    printAiMove();
  }

  public String getAiColours() {
    String AiColours = AiColour1 + " " + AiColourGuess;
    return AiColours;
  }

  public void printAiMove() {
    MessageCli.PRINT_INFO_MOVE.printMessage("HAL-9000", AiColour1, AiColourGuess);
  }
}
