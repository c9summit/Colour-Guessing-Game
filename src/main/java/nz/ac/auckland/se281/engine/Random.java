package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class Random implements Strategies {
  @Override
  public String selectColour() {
    Colour AiColour1Temp = Colour.getRandomColourForAi();
    String AiColour1 = AiColour1Temp.name();

    Colour AiColourGuessTemp = Colour.getRandomColourForAi();
    String AiColourGuess = AiColourGuessTemp.name();
    String AiColours = AiColour1 + " " + AiColourGuess;
    return AiColours;
  }
}
