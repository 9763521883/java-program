class CountFrequency {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1, 1};

        for (int i = 0; i < arr.length; i++) {

            int flag = 0;
			for(int k = 0; k < i; k++){
				if(arr[i]==arr[k]){
					flag = 1;
					break;
				}
			}
			if(flag == 1){
				continue;
			}

            // Count the frequency of arr[i]
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            // Print latest value of count
			
            System.out.println(arr[!i] + " occurs " + count + " times");
        }
    }
}
