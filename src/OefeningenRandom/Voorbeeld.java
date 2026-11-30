package OefeningenRandom;

import java.util.Random;

public class Voorbeeld {
  static void main(String[] args) {
    Random rand = new Random();
    int i = rand.nextInt(20); // waarde van 0 - 20 (20 exclusief)
    System.out.println("Random nummer 0 - 20: " + i);
  }
}
