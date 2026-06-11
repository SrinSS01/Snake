package me.srin;

import de.inetsoftware.jwebassembly.api.annotation.Export;

public class Main {
    @Export
    public static String my_string(String string) {
        return string;
    }

    @Export
    public static float divide(float a, float b) {
        return a / b;
    }

    @Export static Foo foo(int a, int b) {
        return new Foo(a, b);
    }

    @Export static String print_foo(Foo foo) {
        return foo.toString;
    }

    static class Foo {
        int a; int b;
        String toString = "Foo{a=" + getA() + ", b=" + getB() + '}';

        public Foo(int a, int b) {
            this.a = a;
            this.b = b;
        }

        public int getA() {
            return a;
        }

        public int getB() {
            return b;
        }

        public String getToString() {
            return toString;
        }
    }
}
