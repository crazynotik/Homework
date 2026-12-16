package com.homework.oop;

import com.homework.oop.inheritance.Child;
import com.homework.oop.inheritance.Parent;
import com.homework.oop.model.BankAccount;
import com.homework.oop.util.Constants;
import com.homework.oop.util.Counter;
import com.homework.oop.util.MathUtils;

public class Main {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("RU123456789");
        System.out.println("Account number: " + account.getAccountNumber());

        Parent parent = new Parent();
        parent.displayMessage();
        Child child = new Child();
        child.displayMessage();

        int sum = MathUtils.add(15, 25);
        System.out.println("Sum (MathUtils): " + sum);

        new Counter();
        new Counter();
        new Counter();
        System.out.println("Counter objects created: " + Counter.count);

        double radius = 5.0;
        double area = Constants.PI * radius * radius;
        System.out.println("Circle area: " + area);
    }
}
