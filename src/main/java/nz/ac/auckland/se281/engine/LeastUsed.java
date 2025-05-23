package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.model.Colour;

public class LeastUsed implements Strategies {
  private ArrayList<Colour> userPastColours;

  public void setUserPastColours(ArrayList<Colour> userPastColours) {
    this.userPastColours = userPastColours;
  }

  @Override
  public String selectColour() {
    // Select AI Colour
    Colour aiColour1Temp = Colour.getRandomColourForAi();
    String aiColour1 = aiColour1Temp.name();

    // Select AIColourGuess
    int red = 0;
    int green = 0;
    int blue = 0;
    int yellow = 0;
    // Find out how many instances of colours used
    for (Colour c : userPastColours) {
      if (c.name().equals("RED")) {
        red++;
      } else if (c.name().equals("GREEN")) {
        green++;
      } else if (c.name().equals("BLUE")) {
        blue++;
      } else if (c.name().equals("YELLOW")) {
        yellow++;
      }
    }

    // return based on number of instances
    if ((red <= green) && (red <= blue) && (red <= yellow)) {
      return aiColour1 + " " + "RED";
    } else if ((green < red) && (green <= blue) && (green <= yellow)) {
      return aiColour1 + " " + "GREEN";
    } else if ((blue < red) && (blue < green) && (blue <= yellow)) {
      return aiColour1 + " " + "BLUE";
    } else if ((yellow < red) && (yellow < green) && (yellow < blue)) {
      return aiColour1 + " " + "YELLOW";
    }

    return null;
  }
}
