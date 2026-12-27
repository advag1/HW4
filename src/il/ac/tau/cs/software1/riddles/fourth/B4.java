package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String> {
    private String[] strings;
    private int k;
    private int current;

    public B4(String[] strings, int k) {
        this.strings = strings;
        this.k = k;
        this.current = 0;
    }

    @Override
    public boolean hasNext() {
        return current < strings.length * k;
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String result = strings[current % strings.length];
        current++;
        return result;
    }
}