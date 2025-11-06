import java.util.List;

/**
 * Test 4.
 */
class Test4 {
  /**
   * Testing correctness of Task4.
   *
   * @param args Ignored and unused command line arguments.
   */
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();
  
    System.out.println();
    System.out.println("---------- Check Correctness");
    System.out.println("List<Candy> candies1 = List.of(\n" +
        "    new Candy(5, \"Kat Kit\"),\n" +
        "    new Candy(1, \"Menthis\"),\n" +
        "    new Candy(2, \"Strapsil\"));");
    System.out.println("Bag<Candy> bag1 = Bag.of(candies1);");
    System.out.println();
    we.expectReturn("bag1 is (5 + 1 + 2) / 3 rounded down",
        () -> Task4.findAverage(Bag.of(List.of(
                new Candy(5, "Kat Kit"),
                new Candy(1, "Menthis"),
                new Candy(2, "Stapsils")
            ))),
        (5 + 1 + 2) / 3);
        
    System.out.println();
    System.out.println();
    System.out.println("List<Candy> candies2 = List.of(\n" +
        "    new Candy(5, \"Kat Kit\").open(),\n" +
        "    new Candy(1, \"Menthis\").open(),\n" +
        "    new Candy(2, \"Strapsil\").open());");
    System.out.println("Bag<Candy> bag2 = Bag.of(candies2);");
    System.out.println();
    we.expectReturn("bag2 is (5 + 1 + 2) / 3 rounded down",
        () -> Task4.findAverage(Bag.of(List.of(
                new Candy(5, "Kat Kit").open(),
                new Candy(1, "Menthis").open(),
                new Candy(2, "Strapsil").open()
            ))),
        (5 + 1 + 2) / 3);
        
    System.out.println();
    System.out.println();
    System.out.println("List<Candy> candies3 = List.of(\n" +
        "    new Candy(5, \"Kat Kit\").open().eat(),\n" +
        "    new Candy(1, \"Menthis\").open().eat(),\n" +
        "    new Candy(2, \"Strapsil\").open().eat());");
    System.out.println("Bag<Candy> bag3 = Bag.of(candies3);");
    System.out.println();
    we.expectReturn("bag3 is (4 + 0 + 1) / 3 rounded down",
        () -> Task4.findAverage(Bag.of(List.of(
                new Candy(5, "Kat Kit").open().eat(),
                new Candy(1, "Menthis").open().eat(),
                new Candy(2, "Strapsil").open().eat()
            ))),
        (4 + 0 + 1) / 3);
        
    System.out.println();
    System.out.println();
    System.out.println("List<Candy> candies4 = List.of(\n" +
        "    new Candy(0, \"Kat Kit\"),\n" +
        "    new Candy(0, \"Menthis\"),\n" +
        "    new Candy(0, \"Strapsil\"),\n" +
        "    new Candy(0, \"Strapsil\"),\n" +
        "    new Candy(0, \"Strapsil\"));");
    System.out.println("Bag<Candy> bag4 = Bag.of(candies4);");
    System.out.println();
    we.expectReturn("bag4 is (0 + 0 + 0 + 0 + 0) / 3 rounded down",
        () -> Task4.findAverage(Bag.of(List.of(
                new Candy(0, "Kat Kit"),
                new Candy(0, "Menthis"),
                new Candy(0, "Strapsil"),
                new Candy(0, "Strapsil"),
                new Candy(0, "Strapsil")
            ))),
        (0 + 0 + 0 + 0 + 0) / 3);
               
    System.out.println();
    System.out.println("---------- Check Flexibility");
    we.expectCompile("Can take Bag<Candy> containing SubCandy",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "Task4.findAverage(" +
        "Bag.<Candy>of(java.util.List.of(" +
        "new SubCandy(), new SubCandy())))",
        true);
    we.expectCompile("Can take Bag<SubCandy> containing SubCandy",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "Task4.findAverage(" +
        "Bag.<SubCandy>of(java.util.List.of(" +
        "new SubCandy(), new SubCandy())))",
        true);
  }
}