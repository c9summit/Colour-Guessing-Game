package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public abstract class AiStrategy {
  String AiColour1;
  String AiColour2;

  public void getColour() {
    Colour AiColour1Temp = Colour.getRandomColourForAi();
    this.AiColour1 = AiColour1Temp.name();

    Colour AiColour2Temp = Colour.getRandomColourForAi();
    this.AiColour2 = AiColour2Temp.name();
  }

  public void printAiMove() {
    MessageCli.PRINT_INFO_MOVE.printMessage("HAL-9000", AiColour1, AiColour2);
  }
}
