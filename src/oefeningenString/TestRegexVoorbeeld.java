package oefeningenString;

public class TestRegexVoorbeeld {
  static void main(String[] args) {
    RegexVoorbeeld r = new RegexVoorbeeld();

    System.out.println("isTrue: true? " + r.isTrue("true") );
    System.out.println("isTrue: True? " + r.isTrue("True") );
  }
}
