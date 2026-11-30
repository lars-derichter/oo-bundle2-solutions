package OefeningenRandom;

import java.util.Random;

public class RandomOefening {
  // 0. Hebben we een attribuut? Zo ja welk?
  Random r = new Random();

  // 1. Methode bij oefeing 1: genereert een random getal van 1 tot en met
  // parameter limiet
  public int genereerRandomTot(int limiet) {
    return r.nextInt(limiet) + 1; // vanaf 1 ipv 0; en tem limiet ipv tot
  }

  // 2. Methode bij oefening 2: genereert een random getal van minimum
  // tem. maximum: minMax(5, 10) moet 5, 6, 7, 8, 9 of 10 terug geven
  // dus nextInt(6) + 5 -> nextInt(max - min + 1) + 5
  public int genereerMinMax(int min, int max) {
    return r.nextInt(max - min + 1) + min;
  }

}
