class SecondSmallestArrayElement {
    public static void main(String[] args) {
        int[] arr = {15, 5, 25, 10, 5};

        if (arr.length < 2) {
            System.out.println("Array should have at least two elements");
            return;
        }

        int first, second;

        // Step 1: Initialize first and second using first two elements
        if (arr[0] < arr[1]) {
            first = arr[0];
            second = arr[1];
        } else if (arr[0] > arr[1]) {
            first = arr[1];
            second = arr[0];
        } else {
            first = second = arr[0];
        }

        // Step 2: Traverse the rest of the array
        for (int i = 2; i < arr.length; i++) {
            if (arr[i] < first) {
                second = first;
                first = arr[i];
            } else if (arr[i] < second && arr[i] != first) {
                second = arr[i];
            }
        }

        // Step 3: Handle case when no second smallest exists
        if (first == second) {
            System.out.println("No second smallest element (all elements may be same)");
        } else {
            System.out.println("Second smallest element: " + second);
        }
    }
}
