package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class EasyDifficulty extends AiStrategy {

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

  public String aiColours() {
    return getAiColours();
  }
}
