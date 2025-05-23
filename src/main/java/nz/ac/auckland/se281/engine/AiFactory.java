package nz.ac.auckland.se281.engine;

public class AiFactory {
  public static AiStrategy createAi(String difficulty) {
    // Create factory for different difficulties by using switch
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
