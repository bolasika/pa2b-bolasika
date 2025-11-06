import java.util.List;

/**
 * Test 7.
 */
class Test7 {
  /**
   * Testing correctness of Task7.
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
    we.expectReturn("bag1 is tasted correctly",
        () -> Task7.taste(Bag.of(List.of(
              new Candy(5, "Kat Kit").open(),
              new Candy(1, "Menthis"),
              new Candy(2, "Strapsil").open()
            ))).toString(),
        "[ Kat Kit {5} Menthis [0] Strapsil {2} ]");

    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag2 = Bag.of(List.of(\n" +
        "    new Candy(5, \"Kat Kit\").open(),\n" +
        "    new Candy(1, \"Menthis\").open(),\n" +
        "    new Candy(2, \"Strapsils\").open()))");
    System.out.println();
    we.expectReturn("bag2 (all open) is tasted correctly",
        () -> Task7.taste(Bag.of(List.of(
              new Candy(5, "Kat Kit").open(),
              new Candy(1, "Menthis").open(),
              new Candy(2, "Strapsil").open()
            ))).toString(),
        "[ Kat Kit {5} Menthis {1} Strapsil {2} ]");

    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag3 = Bag.of(List.of(\n" +
        "    new Candy(5, \"Kat Kit\"),\n" +
        "    new Candy(1, \"Menthis\"),\n" +
        "    new Candy(2, \"Strapsils\")))");
    System.out.println();
    we.expectReturn("bag3 (all closed) is tasted correctly",
        () -> Task7.taste(Bag.of(List.of(
              new Candy(5, "Kat Kit"),
              new Candy(1, "Menthis"),
              new Candy(2, "Strapsil")
            ))).toString(),
        "[ Kat Kit [4] Menthis [0] Strapsil [1] ]");

    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag4 = Bag.of(List.of(\n" +
        "    new Candy(0, \"Kat Kit\"),\n" +
        "    new Candy(0, \"Menthis\"),\n" +
        "    new Candy(0, \"Strapsils\")))");
    System.out.println();
    we.expectReturn("bag4 (amount 0, closed) is tasted correctly",
        () -> Task7.taste(Bag.of(List.of(
              new Candy(0, "Kat Kit"),
              new Candy(0, "Menthis"),
              new Candy(0, "Strapsil")
            ))).toString(),
        "[ Kat Kit [0] Menthis [0] Strapsil [0] ]");

    System.out.println();
    System.out.println();
    System.out.println("Bag<Candy> bag5 = Bag.of(List.of(\n" +
        "    new Candy(0, \"Kat Kit\").open(),\n" +
        "    new Candy(0, \"Menthis\").open(),\n" +
        "    new Candy(0, \"Strapsils\").open()))");
    System.out.println();
    we.expectReturn("bag5 (amount 0, opened) is tasted correctly",
        () -> Task7.taste(Bag.of(List.of(
              new Candy(0, "Kat Kit").open(),
              new Candy(0, "Menthis").open(),
              new Candy(0, "Strapsil").open()
            ))).toString(),
        "[ Kat Kit {0} Menthis {0} Strapsil {0} ]");

    we.expectReturn("Works with single opened candy",
        () -> Task7.taste(Bag.of(List.of(
              new Candy(5, "Kat Kit").open()
            ))).toString(),
        "[ Kat Kit {5} ]");
    we.expectReturn("Works with single closed candy",
        () -> Task7.taste(Bag.of(List.of(
              new Candy(5, "Kat Kit")
            ))).toString(),
        "[ Kat Kit [4] ]");
    we.expectReturn("Works with no candy",
        () -> Task7.taste(Bag.of(List.of())).toString(),
        "[ ]");
  }
}