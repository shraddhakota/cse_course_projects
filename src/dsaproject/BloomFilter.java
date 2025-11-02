package dsaproject;

import java.util.BitSet;

public class BloomFilter {
    private static final int SIZE = 10000;
    private BitSet bitset = new BitSet(SIZE);
    private int[] seeds = {7, 11, 13};

    private int hash(String s, int seed) {
        long h = 0;
        for (char c : s.toCharArray()) h = seed * h + c;
        return (int) Math.abs(h % SIZE);
    }

    public void add(String s) {
        for (int seed : seeds) bitset.set(hash(s, seed));
    }

    public boolean contains(String s) {
        for (int seed : seeds)
            if (!bitset.get(hash(s, seed))) return false;
        return true;
    }
}

