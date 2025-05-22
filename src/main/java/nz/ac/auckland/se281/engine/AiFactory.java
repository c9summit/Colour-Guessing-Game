package nz.ac.auckland.se281.engine;

public class AiFactory {
  public static AiStrategy createAi(String difficulty) {
    switch (difficulty.toLowerCase()) {
      case "easy":
        return new EasyDifficulty();
      case "medium":
        return new MediumDifficulty();
      case "hard":
        return new HardDifficulty();
    }
    return null;
  }
}
