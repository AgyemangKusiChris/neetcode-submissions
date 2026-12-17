class Solution {
        public int characterReplacement(String s, int k) {
                int[] count = new int[26];
                        int l = 0;
                                int maxFreq = 0;
                                        int best = 0;

                                                for (int r = 0; r < s.length(); r++) {
                                                            count[s.charAt(r) - 'A']++;
                                                                        maxFreq = Math.max(maxFreq, count[s.charAt(r) - 'A']);

                                                                                    while ((r - l + 1) - maxFreq > k) {
                                                                                                    count[s.charAt(l) - 'A']--;
                                                                                                                    l++;
                                                                                                                                }

                                                                                                                                            best = Math.max(best, r - l + 1);
                                                                                                                                                    }

                                                                                                                                                            return best;
                                                                                                                                                                }
                                                                                                                                                                }
