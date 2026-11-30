package OefeningenRandom;

import java.util.ArrayList;
import java.util.Random;

public class Lotto {
  private Random r =  new Random();

  // 1. genereerGetal() -> getal van 1 - 45 (inclusief)
  public int genereerGetal() {
    return r.nextInt(45) + 1;
  }

  // 2. trekking() -> ArrayList met 7 unieke getallen van 1 - 45 (inclusief)
  public ArrayList<Integer> trekking() {
    ArrayList<Integer> getallen = new ArrayList<>();
    while (getallen.size() < 7) {
      int getal = genereerGetal();
      if(! getallen.contains(getal)) {
        getallen.add(getal);
      }
    }
    return getallen;
  }
}
