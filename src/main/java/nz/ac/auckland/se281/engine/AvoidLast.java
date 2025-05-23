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
    Colour aiColour1Temp = Colour.getRandomColourForAi();
    String aiColour1 = aiColour1Temp.name();

    // Pick AI guess
    Colour aiColourGuessTemp = Colour.getRandomColourExcluding(userPastColour);
    String aiColourGuess = aiColourGuessTemp.name();
    String aiColours = aiColour1 + " " + aiColourGuess;
    return aiColours;
  }
}
