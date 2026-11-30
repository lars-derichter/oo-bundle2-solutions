package oefeningenRandom;

public class TestRandomOefening {
  static void main(String[] args) {
    RandomOefening rand = new RandomOefening();
    System.out.println("*** Test genereerRandomTot");
    System.out.println(rand.genereerRandomTot(5)); // getal van 1 tem. 5
    System.out.println(rand.genereerRandomTot(10)); // getal van 1 tem. 10
    System.out.println();
    System.out.println("*** Test genereerMinMax");
    System.out.println(rand.genereerMinMax(5,10));
  }
}
