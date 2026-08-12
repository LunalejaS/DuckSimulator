# Duck Simulator
> Introduction to Strategy Pattern

## Description
The context of this project is about a videogame that simulates the behavior of different types of duck. So, the main goal is to allow different types of ducks to have different flying and quacking behaviors without modifying the "Principal" class: Duck.
- **Note:** The behaviors are represented through interfaces and can be changed at runtime.

## Project Structure
- Package: `FlyBehavior`
1. *interface* `FlyBehavior`
2. class `FlyWithWings`
3. class `FlyNoWay`
4. class `FlyRocketPowered`
- Package: `QuackBehavior`
1. *interface* `QuackBehavior`
2. class `Quack`
3. class `Squeak`
4. class `MuteQuack`
- class `Duck`
- class `MallardDuck`
- class `RubberDuck`
- class `DecoyDuck`
- `Main`

## How to Run
1. Clone or download the repository.
2. Open the project in a Java-compatible IDE such as VS Code, IntelliJ IDEA, or Eclipse.
3. Make sure Java is correctly installed and configured.
4. Run the `Main` class.
5. Check the console output to observe the different duck behaviors.

## Learnings
### Strategy Pattern

The Strategy Pattern allows us to define different behaviors separately from the main `Duck` class.

In this project, flying and quacking behaviors are encapsulated in different classes that implement the `FlyBehavior` and `QuackBehavior` interfaces.

This allows each duck to use different behaviors without modifying the `Duck` class.

### Runtime Behavior Change

One of the main requirements of the exercise is to change a duck's behavior at runtime.

By default, the `DecoyDuck` cannot fly because its flying behavior is `FlyNoWay`. During program execution, we change its flying behavior to
`FlyRocketPowered`.

```java
decoyDuck.setFlyBehavior(new FlyRocketPowered());
```
This allows the same `DecoyDuck` instance to change its flying behavior **without creating a new object or modifying the DecoyDuck class**.


*Last Modification:* 12/08/2026
> Luna A. Sandoval Rodríguez