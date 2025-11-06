import java.util.List;

/**
 * Test 2.
 */
class Test2 {
  /**
   * Testing correctness of Bag.
   *
   * @param args Ignored and unused command line arguments.
   */
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();

    System.out.println("Candy candy1 = new Candy(5, \"Kat Kit\");");
    System.out.println("Candy candy2 = new Candy(1, \"Menthis\");");
    System.out.println("Candy candy3 = new Candy(2, \"Strapsil\");");
    System.out.println("List<Candy> candies = List.of(candy1, candy2, candy3);");
    System.out.println("Bag<Candy> bag = Bag.of(candies);");
    
    System.out.println();
    System.out.println("---------- Check Basic");
    we.expectCompile("Bag has private constructor",
        "new Bag<Candy>(new Candy[] { new Candy(5, \"Kat Kit\") });",
        false);
    
    System.out.println();
    System.out.println("---------- Check Map");
    we.expectReturn("bag.map(candy -> candy.open())",
        () -> Bag.of(List.of(new Candy(5, "Kat Kit"),
                             new Candy(1, "Menthis"),
                             new Candy(2, "Strapsil")))
                  .map(candy -> ((Candy) candy).open()).toString(),
        "[ Kat Kit [5] Menthis [1] Strapsil [2] ]");
    we.expectReturn("bag.map(candy -> candy.eat())",
        () -> Bag.of(List.of(new Candy(5, "Kat Kit"),
                             new Candy(1, "Menthis"),
                             new Candy(2, "Strapsil")))
                 .map(candy -> ((Candy) candy).eat()).toString(),
        "[ Kat Kit {5} Menthis {1} Strapsil {2} ]");
    we.expectReturn("bag.map(candy -> new Candy(candy.getAmount() / 2, candy.getName() + \"0\"))",
        () -> Bag.of(List.of(new Candy(5, "Kat Kit"),
                            new Candy(1, "Menthis"),
                            new Candy(2, "Strapsil")))
                 .map(candy -> new Candy(
                        ((Candy) candy).getAmount() / 2,
                        ((Candy) candy).getName() + "0")).toString(),
        "[ Kat Kit0 {2} Menthis0 {0} Strapsil0 {1} ]");
    we.expectReturn("bag.map(candy -> candy.open()).map(candy -> candy.eat())",
        () -> Bag.of(List.of(new Candy(5, "Kat Kit"),
                            new Candy(1, "Menthis"),
                            new Candy(2, "Strapsil")))
                 .map(candy -> ((Candy) candy).open())
                 .map(candy -> ((Candy) candy).eat()).toString(),
        "[ Kat Kit [4] Menthis [0] Strapsil [1] ]");
    
    System.out.println();
    System.out.println("---------- Check Flexibility of Bag::of");
    we.expectCompile("Bag.of(List<SubCandy>) can return Bag<Candy>",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "Bag<Candy> bag = Bag.of(java.util.List.of(" +
        "new SubCandy()));",
        true);
    we.expectCompile("Bag.of(List<SubCandy>) can return Bag<SubCandy>",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "Bag<SubCandy> bag = Bag.of(java.util.List.of(" +
        "new SubCandy()));",
        true);
    we.expectCompile("Bag.of(List<Candy>) cannot return Bag<Object>",
        "Bag<Object> bag = Bag.of(java.util.List.of(" +
        "new Candy(1, \"Candy\")));",
        false);
    
    System.out.println();
    System.out.println("---------- Check Flexibility of Bag::map");
    we.expectCompile("Bag<SubCandy> res = bag.map(fn);",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "cs2030s.fp.Transformer<Candy, SubCandy> fn = candy -> new SubCandy(); " +
        "Bag<Candy> bag = Bag.of(java.util.List.of(" +
        "new Candy(1, \"Candy\"))); " +
        "Bag<SubCandy> res = bag.map(fn);",
        true);
    we.expectCompile("Bag<Candy> res = bag.map(fn);",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "cs2030s.fp.Transformer<Candy, SubCandy> fn = candy -> new SubCandy(); " +
        "Bag<Candy> bag = Bag.of(java.util.List.of(" +
        "new Candy(1, \"Candy\"))); " +
        "Bag<Candy> res = bag.map(fn);",
        true);
        
    we.expectCompile("Bag<Object> res = bag.map(fn);",
        "class SubCandy extends Candy { SubCandy() { super(0, \"\"); } } " +
        "cs2030s.fp.Transformer<Candy, SubCandy> fn = candy -> new SubCandy(); " +
        "Bag<Candy> bag = Bag.of(java.util.List.of(" +
        "new Candy(1, \"Candy\"))); " +
        "Bag<Object> res = bag.map(fn);",
        false);
  }
}
  