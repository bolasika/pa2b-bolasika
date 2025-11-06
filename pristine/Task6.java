import java.util.ArrayList;
import java.util.List;

/**
 * Task 6.
 */
public class Task6 {
  /**
   * TODO: Rewrite in functional-style.
   * 
   * @param bag The initial bag.
   * @return    Solution to Task 6.
   */
  public static List<Bag<Candy>> splitByAmount(Bag<Candy> bag) {
    ArrayList<ArrayList<Candy>> byAmount = new ArrayList<>();

    for (Candy candy : bag.getCandies()) {
      if (!candy.isOpened()) {
        boolean isInserted = false;
        for (ArrayList<Candy> candies : byAmount) {
          if (candies.get(0).getAmount() == candy.getAmount()) {
            candies.add(candy);
            isInserted = true;
          }
        }

        if (!isInserted) {
          ArrayList<Candy> temp = new ArrayList<>();
          temp.add(candy);
          byAmount.add(temp);
        }
      }
    }

    ArrayList<Bag<Candy>> res = new ArrayList<>();
    
    for (ArrayList<Candy> candies : byAmount) {
      res.add(Bag.of(candies));
    }

    return res;
  }
}
