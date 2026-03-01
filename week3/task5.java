
class UserMainCode {
    public String addNumberStrings(String input1, String input2) {
        StringBuilder result = new StringBuilder();
        int carry = 0;
        int i = input1.length() - 1;
        int j = input2.length() - 1;
        
        // Process both numbers from right to left
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            
            // Add digit from first number if available
            if (i >= 0) {
                sum += input1.charAt(i--) - '0';
            }
            
            // Add digit from second number if available
            if (j >= 0) {
                sum += input2.charAt(j--) - '0';
            }
            
            // Append current digit to result and update carry
            result.append(sum % 10);
            carry = sum / 10;
        }
        
        // Reverse the result since we built it backwards
        return result.reverse().toString();
    }
}