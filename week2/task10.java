class UserMainCode {
    public int sumOfSumsOfDigits(int input1) {  
        int totalSum = 0;
        String numStr = Integer.toString(input1);
        int len = numStr.length();
        for (int i = 0; i < len; i++) {
            int currentSum = 0;
            for (int j = i; j < len; j++) {
                currentSum += numStr.charAt(j) - '0';
            }
            totalSum += currentSum;
        }  
        return totalSum;
    }
}