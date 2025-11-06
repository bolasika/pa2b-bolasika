import java.util.List;

/**
 * Test 3.
 */
class Test3 {
  /**
   * Testing correctness of Task3.
   *
   * @param args Ignored and unused command line arguments.
   */
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();
  
    System.out.println();
    System.out.println("---------- Check Correctness");
    System.out.println("Candy candy1 = new Candy(5, \"Kat Kit\");");
    System.out.println("Candy candy2 = new Candy(1, \"Menthis\");");
    System.out.println("Candy candy3 = new Candy(2, \"Strapsil\");");
    System.out.println("List<Candy> candies = List.of(candy1, candy2, candy3);");
    System.out.println("Bag<Candy> bag = Bag.of(candies);");
    
    System.out.println();
    we.expectReturn("All candies in `bag` are opened and eaten after",
        () -> Task3.eatAllUnopened(Bag.of(List.of(
              new Candy(5, "Kat Kit"),
              new Candy(1, "Menthis"),
              new Candy(2, "Strapsil")
            ))).toString(),
        "[ Kat Kit [4] Menthis [0] Strapsil [1] ]");

    System.out.println();
    System.out.println();
    System.out.println("Candy candy1 = new Candy(5, \"Kat Kit\");");
    System.out.println("Candy candy2 = new Candy(1, \"Menthis\").open();");
    System.out.println("Candy candy3 = new Candy(2, \"Strapsil\");");
    System.out.println("List<Candy> candies = List.of(candy1, candy2, candy3);");
    System.out.println("Bag<Candy> bag = Bag.of(candies);");
    
    System.out.println();
    we.expectReturn("Only unopened candies are opened and eaten after",
        () -> Task3.eatAllUnopened(Bag.of(List.of(
              new Candy(5, "Kat Kit"),
              new Candy(1, "Menthis").open(),
              new Candy(2, "Strapsil")
            ))).toString(),
        "[ Kat Kit [4] Strapsil [1] ]");

    System.out.println();
    System.out.println();
    System.out.println("Candy candy1 = new Candy(5, \"Kat Kit\").open();");
    System.out.println("Candy candy2 = new Candy(1, \"Menthis\").open();");
    System.out.println("Candy candy3 = new Candy(2, \"Strapsil\").open();");
    System.out.println("List<Candy> candies = List.of(candy1, candy2, candy3);");
    System.out.println("Bag<Candy> bag = Bag.of(candies);");
    
    System.out.println();
    we.expectReturn("All opened result in empty bag",
        () -> Task3.eatAllUnopened(Bag.of(List.of(
              new Candy(5, "Kat Kit").open(),
              new Candy(1, "Menthis").open(),
              new Candy(2, "Strapsil").open()
            ))).toString(),
        "[ ]");

    we.expectReturn("Works with empty bag",
        () -> Task3.eatAllUnopened(Bag.of(List.of())).toString(),
        "[ ]");
               
    System.out.println();
    System.out.println("---------- Check Flexibility");
    we.expectCompile("Can take Bag<Candy> containing SubCandy",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "Task3.eatAllUnopened(" +
        "Bag.<Candy>of(java.util.List.of(" +
        "new SubCandy(), new SubCandy())))",
        true);
    we.expectCompile("Can take Bag<SubCandy> containing SubCandy",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "Task3.eatAllUnopened(" +
        "Bag.<SubCandy>of(java.util.List.of(" +
        "new SubCandy(), new SubCandy())))",
        true);

    we.expectCompile("Can return Bag<Candy> containing SubCandy",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "Bag<Candy> sub3 = Task3.eatAllUnopened(Bag.of(" +
        "java.util.List.of(" +
        "new SubCandy(), new SubCandy())));",
        true);

    we.expectCompile("No need to return Bag<SubCandy> containing SubCandy",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "Bag<SubCandy> sub4 = Task3.eatAllUnopened(Bag.of(" +
        "java.util.List.of(" +
        "new SubCandy(), new SubCandy())));",
        false);
  }
}