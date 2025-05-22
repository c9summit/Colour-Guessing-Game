package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLast implements Strategies {
  Colour userPastColour;

  public void setUserPastColour(Colour userPastColour) {
    this.userPastColour = userPastColour;
  }

  @Override
  public String selectColour() {

    // Pick AI colour
    Colour AiColour1Temp = Colour.getRandomColourForAi();
    String AiColour1 = AiColour1Temp.name();

    // Pick AI guess
    Colour AiColourGuessTemp = Colour.getRandomColourExcluding(userPastColour);
    String AiColourGuess = AiColourGuessTemp.name();
    String AiColours = AiColour1 + " " + AiColourGuess;
    return AiColours;
  }
}
