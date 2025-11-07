public class ArrFreq {
    public static void main(String[] args) {
        int[] arr = {1,2,4,2,4,2,5,2,1,4,53,1,4,25,25,2,54};
        int n = arr.length;
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;

            int count = 1;
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println(arr[i] + " occurs " + count + " times");
        }
    }
}
