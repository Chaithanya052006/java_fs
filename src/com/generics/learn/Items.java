package com.generics.learn;

public class Items<T,S,M>{
    T name;
    S a;
    M b;

    public Items(T name, S a, M b) {
        this.name = name;
        this.a = a;
        this.b = b;
    }

    public T getName() {
        return name;
    }

    public S getA() {
        return a;
    }

    public M getB() {
        return b;
    }
}
