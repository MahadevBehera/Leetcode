class Solution {
  static ArrayList<Integer> leaders(int arr[]) {
    ArrayList<Integer> result = new ArrayList<>();
    int n = arr.length;
    int leader = arr[n - 1];
    result.add(leader);

    for (int i = n - 2; i >= 0; i--) {
      if (arr[i] >= leader) {
        leader = arr[i];
        result.add(leader);
      }
    }
    Collections.reverse(result);
    return result;
  }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna