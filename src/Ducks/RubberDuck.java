package Ducks;

import FlyBehavior.FlyNoWay;
import QuackBehavior.Squeak;

public class RubberDuck extends Duck {
    public RubberDuck() {
        setFlyBehavior(new FlyNoWay());
        setQuackBehavior(new Squeak());
    }

    public void display() {
        System.out.println("The Duck is a Rubber Duck.");
    }

}