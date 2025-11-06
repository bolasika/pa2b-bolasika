import java.util.List;

/**
 * Test 5.
 */
class Test5 {
  /**
   * Testing correctness of Task5.
   *
   * @param args Ignored and unused command line arguments.
   */
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();
  
    System.out.println("---------- Check Correctness");
    System.out.println("Bag<Candy> bag1 = Bag.of(List.of(\n" +
        "    new Candy(5, \"Kat Kit\").open(),\n" +
        "    new Candy(1, \"Menthis\"),\n" +
        "    new Candy(2, \"Strapsils\").open()))");
    System.out.println();
    we.expectReturn("bag1 is split correctly",
        () -> Task5.split(Bag.of(List.of(
              new Candy(5, "Kat Kit").open(),
              new Candy(1, "Menthis"),
              new Candy(2, "Strapsil").open()
            ))).toString(),
        "[ Kat Kit [1] Kat Kit [1] Kat Kit [1] Kat Kit [1] Kat Kit [1] " +
        "Strapsil [1] Strapsil [1] ]");
        
    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag2 = Bag.of(List.of(\n" +
        "    new Candy(5, \"Kat Kit\").open(),\n" +
        "    new Candy(1, \"Menthis\").open(),\n" +
        "    new Candy(2, \"Strapsils\").open()))");
    System.out.println();
    we.expectReturn("bag2 is split correctly",
        () -> Task5.split(Bag.of(List.of(
              new Candy(5, "Kat Kit").open(),
              new Candy(1, "Menthis").open(),
              new Candy(2, "Strapsil").open()
            ))).toString(),
        "[ Kat Kit [1] Kat Kit [1] Kat Kit [1] Kat Kit [1] Kat Kit [1] " +
        "Menthis [1] Strapsil [1] Strapsil [1] ]");
        
    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag3 = Bag.of(List.of(\n" +
        "    new Candy(5, \"Kat Kit\"),\n" +
        "    new Candy(1, \"Menthis\",\n" +
        "    new Candy(2, \"Strapsils\").open()))");
    System.out.println();
    we.expectReturn("bag3 is split correctly",
        () -> Task5.split(Bag.of(List.of(
              new Candy(5, "Kat Kit"),
              new Candy(1, "Menthis"),
              new Candy(2, "Strapsil").open()
            ))).toString(),
        "[ Strapsil [1] Strapsil [1] ]");
        
    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag4 = Bag.of(List.of(\n" +
        "    new Candy(5, \"Kat Kit\"),\n" +
        "    new Candy(1, \"Menthis\",\n" +
        "    new Candy(2, \"Strapsils\")))");
    System.out.println();
    we.expectReturn("bag4 is split correctly",
        () -> Task5.split(Bag.of(List.of(
              new Candy(5, "Kat Kit"),
              new Candy(1, "Menthis"),
              new Candy(2, "Strapsil")
            ))).toString(),
        "[ ]");
        
    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag5 = Bag.of(List.of(\n" +
        "    new Candy(1, \"Kat Kit\").open().eat(),\n" +
        "    new Candy(1, \"Menthis\").open().eat(),\n" +
        "    new Candy(1, \"Strapsils\").open().eat()))");
    System.out.println();
    we.expectReturn("bag5 is split correctly",
        () -> Task5.split(Bag.of(List.of(
              new Candy(0, "Kat Kit").open().eat(),
              new Candy(0, "Menthis").open().eat(),
              new Candy(0, "Strapsil").open().eat()
            ))).toString(),
        "[ ]");
        
    System.out.println();
    we.expectReturn("Works on empty bag",
        () -> Task5.split(Bag.of(List.of())).toString(),
        "[ ]");
  }
}