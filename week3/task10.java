import java.io.*;
import java.util.*;

class UserMainCode {
    public int AddSub(int input1, int input2) {
        int N = input1;
        int opt = input2;
        
        // Formula: group terms in pairs
        int pairs = N / 2;
        int remainder = N % 2;
        
        int result;
        if (opt == 1) {
            // opt=1: starts with subtract: (N - (N-1)) + ((N-2) - (N-3)) + ...
            // Each pair = 1, remainder term = +N if odd position
            result = pairs;
            if (remainder == 1) {
                result += N;
            }
        } else {
            // opt=2: starts with add: (N + (N-1)) - ((N-2) + (N-3)) - ...
            // Each pair = -(2N-3), remainder term = +N if odd position  
            result = -pairs * (2 * N - 3);
            if (remainder == 1) {
                result += N;
            }
        }
        
        return result;
    }
}