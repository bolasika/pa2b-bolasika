/**
 * Test 1.
 */
class Test1 {
  /**
   * Testing correctness of Candy.
   *
   * @param args Ignored and unused command line arguments.
   */
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();
  
    System.out.println("---------- Check Correctness");
    we.expectReturn("new Candy(5, \"Kat Kit\") creates new candy",
        () -> new Candy(5, "Kat Kit").toString(),
        "Kat Kit {5}");
    we.expectReturn("new Candy(5, \"Kat Kit\").getAmount()",
        () -> new Candy(5, "Kat Kit").getAmount(),
        5);
    we.expectReturn("new Candy(5, \"Kat Kit\").getName()",
        () -> new Candy(5, "Kat Kit").getName(),
        "Kat Kit");
    we.expectReturn("new Candy(5, \"Kat Kit\").isOpened()",
        () -> new Candy(5, "Kat Kit").isOpened(),
        false);
  
    we.expectReturn("new Candy(5, \"Kat Kit\").eat() does not affect candy",
        () -> new Candy(5, "Kat Kit").eat().toString(),
        "Kat Kit {5}");
    we.expectReturn("new Candy(5, \"Kat Kit\").eat().getAmount()",
        () -> new Candy(5, "Kat Kit").eat().getAmount(),
        5);
    we.expectReturn("new Candy(5, \"Kat Kit\").eat().getName()",
        () -> new Candy(5, "Kat Kit").eat().getName(),
        "Kat Kit");
    we.expectReturn("new Candy(5, \"Kat Kit\").eat().isOpened()",
        () -> new Candy(5, "Kat Kit").eat().isOpened(),
        false);
  
    we.expectReturn("new Candy(5, \"Kat Kit\").open().eat() does affect candy",
        () -> new Candy(5, "Kat Kit").open().eat().toString(),
        "Kat Kit [4]");
    we.expectReturn("new Candy(5, \"Kat Kit\").open().eat().getAmount()",
        () -> new Candy(5, "Kat Kit").open().eat().getAmount(),
        4);
    we.expectReturn("new Candy(5, \"Kat Kit\").open().eat().getName()",
        () -> new Candy(5, "Kat Kit").open().eat().getName(),
        "Kat Kit");
    we.expectReturn("new Candy(5, \"Kat Kit\").open().eat().isOpened()",
        () -> new Candy(5, "Kat Kit").open().eat().isOpened(),
        true);
  
    System.out.println();
    System.out.println("---------- Check Eat and Open");
    System.out.println("Candy candy1 = new Candy(1, \"Candy\");");
    Candy candy1 = new Candy(1, "Candy");

    we.expectReturn("new Candy(1, \"Kat Kit\").open().eat().eat().getAmount()",
        () -> new Candy(1, "Kat Kit").open().eat().eat().getAmount(),
        0);
    we.expectReturn("candy1.eat() == candy1",
        () -> candy1.eat() == candy1,
        true);

    System.out.println("Candy candy2 = candy1.open();");
    Candy candy2 = candy1.open();

    we.expectReturn("candy2.open() == candy2",
        () -> candy2.open() == candy2,
        true);

    System.out.println("Candy candy3 = candy2.eat();");
    Candy candy3 = candy2.eat();
    
    we.expectReturn("candy3.eat() == candy3",
        () -> candy3.eat() == candy3,
        true);
    
    we.expectReturn("candy1 != candy2",
        () -> candy1 != candy2,
        true);
    we.expectReturn("candy1 != candy3",
        () -> candy1 != candy3,
        true);
    we.expectReturn("candy2 != candy3",
        () -> candy2 != candy3,
        true);
  
    System.out.println();
    System.out.println("---------- Check Immutability");
    System.out.println("Candy close = new Candy(5, \"Kat Kit\");");
    System.out.println("Candy open = close.open();");
    System.out.println("Candy reopen = open.open();");
    System.out.println("Candy eat1 = open.eat();");
    System.out.println("Candy eat2 = eat1.eat();");
  
    Candy close = new Candy(5, "Kat Kit");
    Candy open = close.open();
    Candy reopen = open.open();
    Candy eat1 = open.eat();
    Candy eat2 = eat1.eat();
  
    we.expectReturn("`close` is unchanged",
        () -> close.toString(),
        "Kat Kit {5}");
    we.expectReturn("`open` is opened but uneaten",
        () -> open.toString(),
        "Kat Kit [5]");
    we.expectReturn("`reopen` == `open`",
        () -> reopen == open,
        true);
    we.expectReturn("`eat1` is opened and eaten once",
        () -> eat1.toString(),
        "Kat Kit [4]");
    we.expectReturn("`eat2` is opened and eaten twice",
        () -> eat2.toString(),
        "Kat Kit [3]");
  
    System.out.println();
    System.out.println("---------- Check Not Final");
    we.expectCompile("Candy can be subclassed",
        "class SubCandy extends Candy { SubCandy() { super(1, \"\"); } }",
        true);
  }
}
  