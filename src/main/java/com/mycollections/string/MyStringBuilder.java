package com.mycollections.string;

/**
 * Constructeur de chaîne mutable simplifié (à la manière de StringBuilder).
 */
public class MyStringBuilder {
    private char[] buf;
    private int len;

    public MyStringBuilder() { this(16); }

    public MyStringBuilder(int capacity) { buf = new char[capacity]; }

    private void ensure(int add) {
        if (len + add <= buf.length) return;
        int newCap = Math.max(buf.length * 2, len + add);
        char[] n = new char[newCap];
        System.arraycopy(buf, 0, n, 0, len);
        buf = n;
    }

    public MyStringBuilder append(String s) {
        if (s == null) s = "null";
        int n = s.length();
        ensure(n);
        s.getChars(0, n, buf, len);
        len += n;
        return this;
    }

    public MyStringBuilder append(char c) {
        ensure(1);
        buf[len++] = c;
        return this;
    }

    public MyStringBuilder append(int x) {
        return append(String.valueOf(x));
    }

    public MyStringBuilder append(MyString s) {
        return append(s == null ? "null" : s.toString());
    }

    public int length() { return len; }

    @Override
    public String toString() {
        return new String(buf, 0, len);
    }
}
