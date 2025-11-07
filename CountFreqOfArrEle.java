class CountFreqOfArrEle {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 1, 2, 4, 4};
        int[] freq = new int[arr.length];
        int visited = -1;

        for (int i = 0; i < arr.length; i++) {
            int count = 1;
            if (freq[i] == visited) {
                continue;
            }
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    freq[j] = visited;
                }
            }
            freq[i] = count;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != visited) {
                System.out.println("Element " + arr[i] + " occurs " + freq[i] + " times");
            }
        }
    }
}
