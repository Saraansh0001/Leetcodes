class Solution {
    public int flipLights(int n, int presses) {

        if (presses == 0) return 1;

        Set<String> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses) continue;

            if ((presses - count) % 2 != 0) continue;

            StringBuilder s = new StringBuilder();

            for (int i = 1; i <= n; i++) {

                boolean on = true;

                // Button 1: All bulbs
                if ((mask & 1) != 0)
                    on = !on;

                // Button 2: Even bulbs
                if ((mask & 2) != 0 && i % 2 == 0)
                    on = !on;

                // Button 3: Odd bulbs
                if ((mask & 4) != 0 && i % 2 == 1)
                    on = !on;

                // Button 4: 3k + 1
                if ((mask & 8) != 0 && (i - 1) % 3 == 0)
                    on = !on;

                s.append(on ? '1' : '0');
            }

            set.add(s.toString());
        }

        return set.size();
    }
}
