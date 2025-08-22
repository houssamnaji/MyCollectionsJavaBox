package com.mycollections.string;

import java.util.Arrays;

/**
 * Chaîne immuable simplifiée (à la manière de String).
 */
public final class MyString {
    private final char[] value;

    public MyString(char[] value) {
        this.value = Arrays.copyOf(value, value.length);
    }

    public MyString(String s) {
        this.value = s.toCharArray();
    }

    public int length() { return value.length; }

    public char charAt(int index) {
        if (index < 0 || index >= value.length) throw new IndexOutOfBoundsException();
        return value[index];
    }

    public MyString concat(MyString other) {
        char[] out = new char[this.value.length + other.value.length];
        System.arraycopy(this.value, 0, out, 0, this.value.length);
        System.arraycopy(other.value, 0, out, this.value.length, other.value.length);
        return new MyString(out);
    }

    public MyString substring(int begin, int end) {
        if (begin < 0 || end > value.length || begin > end) throw new IndexOutOfBoundsException();
        char[] out = Arrays.copyOfRange(value, begin, end);
        return new MyString(out);
    }

    @Override
    public String toString() { return new String(value); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MyString)) return false;
        MyString other = (MyString) o;
        if (other.value.length != this.value.length) return false;
        for (int i = 0; i < value.length; i++) if (value[i] != other.value[i]) return false;
        return true;
    }

    @Override
    public int hashCode() {
        int h = 0;
        for (char c : value) h = 31 * h + c;
        return h;
    }
}
