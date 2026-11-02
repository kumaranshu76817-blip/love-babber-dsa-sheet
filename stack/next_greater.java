
import java.util.ArrayList;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Arrays;

public class next_greater {

    public ArrayList<Integer> nextGreater(int[] arr) {

        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            result.add(-1);
        }

        Deque<Integer> st = new ArrayDeque<>();

        for (int i = arr.length - 1; i >= 0; i--) {

            int curr = arr[i];

            while (!st.isEmpty() && st.peek() <= curr) {
                st.pop();
            }

            if (!st.isEmpty()) {
                result.set(i, st.peek());
            }

            st.push(curr);
        }

        return result;
    }

    public static void main(String[] args) {

        next_greater obj = new next_greater();

        int[] arr = {4, 8, 2, 10, 6};

        ArrayList<Integer> ans = obj.nextGreater(arr);

        System.out.println("Original Array: " + Arrays.toString(arr));

        System.out.println("Next Greater Elements: " + ans);
    }
}
