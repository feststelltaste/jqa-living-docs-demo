package com.demo;

public class ClassB {
    private ClassA classA;

    public ClassB(ClassA classA) {
        this.classA = classA;
    }

    public void doWork() {
        System.out.println("ClassB is doing work and delegating to ClassA...");
        classA.doSomething();
    }
}
