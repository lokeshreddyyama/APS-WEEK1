import java.io.*;
import java.util.*;

class UserMainCode {
    public int NthPrime(int input1) {
        if (input1 == 1) return 2;
        
        int count = 1;  // 2 is 1st prime
        int number = 3; 
        
        while (count < input1 - 1) {  // ← FIXED: count < input1 - 1
            number += 2;
            if (isPrime(number)) {
                count++;
            }
        }
        
        return number;
    }
    
    private boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}