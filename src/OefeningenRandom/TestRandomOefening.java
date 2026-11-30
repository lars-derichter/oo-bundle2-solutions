package OefeningenRandom;

public class TestRandomOefening {
  static void main(String[] args) {
    RandomOefening rand = new RandomOefening();
    System.out.println("*** Test genereerRandomTot");
    System.out.println(rand.genereerRandomTot(5));
    System.out.println(rand.genereerRandomTot(10));
  }
}
