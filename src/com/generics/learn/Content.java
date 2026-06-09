package com.generics.learn;

public class Content<T extends Number> {
    T name;
    public void setName(T name)
    {
        this.name=name;
    }
    public T getName()
    {
        return name;
    }

}
