class Solution {
        public String minWindow(String s, String t) {
                if (s.length() < t.length()) {
                            return "";
                                    }

                                            int[] need = new int[128];
                                                    for (int i = 0; i < t.length(); i++) {
                                                                need[t.charAt(i)]++;
                                                                        }

                                                                                int missing = t.length();
                                                                                        int l = 0;
                                                                                                int bestStart = 0;
                                                                                                        int bestLen = Integer.MAX_VALUE;

                                                                                                                for (int r = 0; r < s.length(); r++) {
                                                                                                                            char c = s.charAt(r);
                                                                                                                                        if (need[c] > 0) {
                                                                                                                                                        missing--;
                                                                                                                                                                    }
                                                                                                                                                                                need[c]--;

                                                                                                                                                                                            while (missing == 0) {
                                                                                                                                                                                                            if (r - l + 1 < bestLen) {
                                                                                                                                                                                                                                bestLen = r - l + 1;
                                                                                                                                                                                                                                                    bestStart = l;
                                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                                                    char left = s.charAt(l);
                                                                                                                                                                                                                                                                                                    need[left]++;
                                                                                                                                                                                                                                                                                                                    if (need[left] > 0) {
                                                                                                                                                                                                                                                                                                                                        missing++;
                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                        l++;
                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                                                                                                                    if (bestLen == Integer.MAX_VALUE) {
                                                                                                                                                                                                                                                                                                                                                                                                                return "";
                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                return s.substring(bestStart, bestStart + bestLen);
                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                    }
