package com.charan;

public class Animal {

    Animal()
    {
        System.out.println("Animal Constructor");
    }
}

class Dog extends Animal
{
    Dog()
    {
        super();
        System.out.println("Dog Constructor");
    }

    public static void main(String[] args)
    {
        Animal d = new Animal();
    }
}