package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class Random implements Strategies {
  @Override
  public String selectColour() {
    // Get radom colour for AI
    Colour aiColour1Temp = Colour.getRandomColourForAi();
    String aiColour1 = aiColour1Temp.name();

    // Get random AI colour guess
    Colour aiColourGuessTemp = Colour.getRandomColourForAi();
    String aiColourGuess = aiColourGuessTemp.name();
    String aiColours = aiColour1 + " " + aiColourGuess;
    return aiColours;
  }
}
