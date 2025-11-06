import java.util.ArrayList;

/**
 * Task 3.
 */
public class Task3 {
  /**
   * TODO: Make parameter more flexible.
   * TODO: Rewrite in functional-style.
   * 
   * HINT: to list then array.
   * 
   * @param bag The initial bag.
   * @return    Solution to Task 3.
   */
  public static Bag<Candy> eatAllUnopened(Bag<Candy> bag) {
    ArrayList<Candy> eaten = new ArrayList<>();

    for (Candy candy : bag.getCandies()) {
      if (candy.isOpened()) {
      } else {
        eaten.add(candy.open().eat());
      }
    }

    return Bag.of(eaten);
  }
}
