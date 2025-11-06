/**
 * Task 4.
 */
public class Task4 {
  /**
   * TODO: Make parameter more flexible.
   * TODO: Rewrite in functional-style.
   * 
   * HINT: to list then array.
   * 
   * @param bag The initial bag.
   * @return    Solution to Task 4.
   */
  public static int findAverage(Bag<Candy> bag) {
    int sum = 0;
    int count = 0;

    for (Candy candy : bag.getCandies()) {
      count += 1;
      sum += candy.getAmount();
    }

    return sum / count;
  }
}
