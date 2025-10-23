package org.multithreading.instance_of_method;

public class Main {
    static void main() {
        Child ogChild = new Child();
        Parent parentChild = new Child();

        System.out.println(ogChild instanceof Child); // true
        System.out.println(parentChild instanceof Child); // true
        System.out.println(ogChild instanceof Parent); // true
        System.out.println(parentChild instanceof Parent); // true
    }
}
