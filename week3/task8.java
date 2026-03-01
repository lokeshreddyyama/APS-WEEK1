import java.io.*;
import java.util.*;

class UserMainCode {
    public int series(int input1, int input2, int input3, int input4) {
        int a = input1;
        int b = input2; 
        int c = input3;
        int n = input4;
        
        if (n == 1) return a;
        if (n == 2) return b;
        if (n == 3) return c;
        
        int gap1 = b - a;  // 2
        int gap2 = c - b;  // 3
        
        int current = c;
        int steps = n - 3;  // Steps needed after c
        
        // Alternate gaps: gap1, gap2, gap1, gap2...
        for (int i = 0; i < steps; i++) {
            if (i % 2 == 0) {
                current += gap1;  // Even steps: gap1
            } else {
                current += gap2;  // Odd steps: gap2
            }
        }
        
        return current;
    }
}