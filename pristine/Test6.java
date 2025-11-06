import java.util.List;

/**
 * Test 6.
 */
class Test6 {
  /**
   * Testing correctness of Task6.
   *
   * @param args Ignored and unused command line arguments.
   */
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();
    
    System.out.println("---------- Check Correctness");
    System.out.println("Bag<Candy> bag1 = Bag.of(List.of(\n" +
        "    new Candy(5, \"Kat Kit\"),\n" +
        "    new Candy(1, \"Menthis\"),\n" +
        "    new Candy(2, \"Strapsils\")))");
    System.out.println();
    we.expectReturn("bag1 goes into 3 bags",
        () -> Task6.splitByAmount(Bag.of(List.of(
              new Candy(5, "Kat Kit"),
              new Candy(1, "Menthis"),
              new Candy(2, "Strapsil")
            ))).toString(),
        "[[ Kat Kit {5} ], [ Menthis {1} ], [ Strapsil {2} ]]");
        
    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag2 = Bag.of(List.of(\n" +
        "    new Candy(1, \"Kat Kit\"),\n" +
        "    new Candy(1, \"Menthis\"),\n" +
        "    new Candy(1, \"Strapsils\")))");
    System.out.println();
    we.expectReturn("bag2 goes into 1 bag",
        () -> Task6.splitByAmount(Bag.of(List.of(
              new Candy(1, "Kat Kit"),
              new Candy(1, "Menthis"),
              new Candy(1, "Strapsil")
            ))).toString(),
        "[[ Kat Kit {1} Menthis {1} Strapsil {1} ]]");
        
    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag3 = Bag.of(List.of(\n" +
        "    new Candy(1, \"Kat Kit\"),\n" +
        "    new Candy(2, \"Menthis\"),\n" +
        "    new Candy(1, \"Strapsil\")))");
    System.out.println();
    we.expectReturn("bag3 goes into 2 bags with correct order",
        () -> Task6.splitByAmount(Bag.of(List.of(
              new Candy(1, "Kat Kit"),
              new Candy(2, "Menthis"),
              new Candy(1, "Strapsil")
            ))).toString(),
        "[[ Kat Kit {1} Strapsil {1} ], [ Menthis {2} ]]");
        
    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag4 = Bag.of(List.of(\n" +
        "    new Candy(7, \"Kat Kit\"),\n" +
        "    new Candy(1, \"Menthis\"),\n" +
        "    new Candy(7, \"Strapsil\")))");
    System.out.println();
    we.expectReturn("bag4 goes into 2 bags with correct order",
        () -> Task6.splitByAmount(Bag.of(List.of(
              new Candy(7, "Kat Kit"),
              new Candy(1, "Menthis"),
              new Candy(7, "Strapsil")
            ))).toString(),
        "[[ Kat Kit {7} Strapsil {7} ], [ Menthis {1} ]]");
        
    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag5 = Bag.of(List.of(\n" +
        "    new Candy(7, \"Kat Kit\").open(),\n" +
        "    new Candy(1, \"Menthis\").open(),\n" +
        "    new Candy(7, \"Strapsil\").open()))");
    System.out.println();
    we.expectReturn("bag5 goes into 0 bag",
        () -> Task6.splitByAmount(Bag.of(List.of(
              new Candy(7, "Kat Kit").open(),
              new Candy(1, "Menthis").open(),
              new Candy(7, "Strapsil").open()
            ))).toString(),
        "[]");
        
    System.out.println();
    we.expectReturn("Works with single candy",
        () -> Task6.splitByAmount(Bag.of(List.of(
              new Candy(7, "Kat Kit")
            ))).toString(),
        "[[ Kat Kit {7} ]]");
    we.expectReturn("Works with no candy",
        () -> Task6.splitByAmount(Bag.of(List.of())).toString(),
        "[]");
  }
}