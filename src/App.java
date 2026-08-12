import FlyBehavior.FlyRocketPowered;
import Ducks.*;

public class App {
    public static void main(String[] args) throws Exception {
        // Review the behavior of a Mallard Duck
        MallardDuck mallardDuck = new MallardDuck();
        System.out.println("> Mallard Duck:");
        mallardDuck.performFly();
        mallardDuck.performQuack();
        System.out.println();

        // Review the behavior of a Rubber Duck
        RubberDuck rubberDuck = new RubberDuck();
        System.out.println("> Rubber Duck:");
        rubberDuck.performFly();
        rubberDuck.performQuack();
        System.out.println();

        // Review the behavior of a Decoy Duck (before the change)
        DecoyDuck decoyDuck = new DecoyDuck();
        System.out.println("> Decoy Duck (before the change):");
        decoyDuck.performFly();
        decoyDuck.performQuack();
        System.out.println();

        // Change the behavior of DecoyDuck in runtime
        decoyDuck.setFlyBehavior(new FlyRocketPowered());
        System.out.println("> Decoy Duck (after the change):");
        decoyDuck.performFly();
        decoyDuck.performQuack();
    }
}