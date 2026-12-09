import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class NumberTriangle {

  private final int root;

  private NumberTriangle left;
  private NumberTriangle right;

  /**
   * Constructs a NumberTriangle with the given value at its root and no children.
   *
   * @param root the value at the root of this NumberTriangle
   */
  public NumberTriangle(int root) {
    this.root = root;
  }

  /**
   * Sets the left child of this NumberTriangle.
   *
   * @param left the NumberTriangle to use as the left child
   */
  public void setLeft(NumberTriangle left) {
    this.left = left;
  }

  /**
   * Sets the right child of this NumberTriangle.
   *
   * @param right the NumberTriangle to use as the right child
   */
  public void setRight(NumberTriangle right) {
    this.right = right;
  }

  /**
   * Returns the value stored at the root of this NumberTriangle.
   *
   * @return the root value
   */
  public int getRoot() {
    return root;
  }

  /**
   * Reports whether this NumberTriangle has no children.
   *
   * @return true if and only if both children are null
   */
  public boolean isLeaf() {
    return right == null && left == null;
  }

  /**
   * Follows path through this NumberTriangle ('l' = left, 'r' = right) and returns
   * the root value at the end of the path.
   *
   * @param path the path to follow through this NumberTriangle
   * @return the root value at the location indicated by path
   */
  public int retrieve(String path) {
    NumberTriangle node = this;
    for (int i = 0; i < path.length(); i++) {
      if (path.charAt(i) == 'l') {
        node = node.left;
      } else {
        node = node.right;
      }
    }
    return node.root;
  }

  /**
   * Reads in the NumberTriangle structure from a file.
   *
   * @param fname the file to load the NumberTriangle structure from
   * @return the topmost NumberTriangle object in the structure read from the file
   * @throws IOException may naturally occur if an issue reading the file occurs
   */
  public static NumberTriangle loadTriangle(String fname) throws IOException {
    BufferedReader br = Files.newBufferedReader(Path.of(fname));
    NumberTriangle top = null;
    List<NumberTriangle> previousRow = new ArrayList<>();

    String line = br.readLine();
    while (line != null) {
      String[] parts = line.split(" ");
      List<NumberTriangle> currentRow = new ArrayList<>();
      for (String part : parts) {
        currentRow.add(new NumberTriangle(Integer.parseInt(part)));
      }

      if (previousRow.isEmpty()) {
        top = currentRow.get(0);
      } else {
        for (int j = 0; j < previousRow.size(); j++) {
          NumberTriangle parent = previousRow.get(j);
          parent.setLeft(currentRow.get(j));
          parent.setRight(currentRow.get(j + 1));
        }
      }

      previousRow = currentRow;
      line = br.readLine();
    }
    br.close();
    return top;
  }

  /**
   * Loads the example triangle and prints its root value.
   *
   * @param args unused
   * @throws IOException if the file cannot be read
   */
  public static void main(String[] args) throws IOException {
    NumberTriangle mt = NumberTriangle.loadTriangle("input_tree.txt");
    System.out.println("Root of the triangle: " + mt.getRoot());
  }
}