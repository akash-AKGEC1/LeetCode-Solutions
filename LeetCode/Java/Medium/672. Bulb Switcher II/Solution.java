
import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {

        Set<String> set = new HashSet<>();

        int total = 1 << 4;

        // All possible button combinations
        for (int mask = 0; mask < total; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            StringBuilder s = new StringBuilder();

            for (int i = 1; i <= n; i++) {

                int bulb = 1;

                if ((mask & 1) != 0) bulb ^= 1;
                if ((mask & 2) != 0 && i % 2 == 0) bulb ^= 1;
                if ((mask & 4) != 0 && i % 2 == 1) bulb ^= 1;
                if ((mask & 8) != 0 && i % 3 == 1) bulb ^= 1;

                s.append(bulb);
            }

            set.add(s.toString());
        }

        return set.size();
    }
}
