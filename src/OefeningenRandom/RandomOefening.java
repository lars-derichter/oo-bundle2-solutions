package OefeningenRandom;

import java.util.Random;

public class RandomOefening {
  // 1. Hebben we een attribuut? Zo ja welk?
  Random r = new Random();

  // 2. Methode bij oefeing 1: genereert een random getal van 1 tot en met
  // parameter limiet
  public int genereerRandomTot(int limiet) {
    return r.nextInt(limiet) + 1; // vanaf 1 ipv 0; en tem limiet ipv tot
  }

}
