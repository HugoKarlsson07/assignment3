# Task 3: More design patterns

* Observer, Factory (Method), Bridge. For each of these design patterns, answer the following questions:
* Is there any place where you are already using this pattern, whether intentionally or not? Which deisng problems did you solve by using it?
* Is there any place where you can improve your design by using this pattern? Which design problems would you solve by using it? If not, why would your design not be improved by using it?
* Update your design and UML diagram with the improvements you've identified.

## Observer

### Are we already using it?

Yes. World keeps a list of WorldObservers and notifies them when something changes. DrawPanel implements the interface and repaints itself. Swing also uses the pattern. Our button listeners and TimerListener are observers.

### Which problems did it solve?

The model no longer depends on the view, and the controller no longer has to tell the view to repaint. We can add new views without changing World.

### Can we improve by using it more?

No. The only thing that needs to react to changes in the model is the view, and that's already covered. Adding more would only make the design more complex.

## Factory (Method)

### Are we already using it?

No. We create cars directly with new Volvo240() and new Saab95().

### Can we improve by using it?

Yes. We can add a CarFactory that creates the cars. CarApplication then only depends on CarFactory and the abstract Car, not on the concrete car classes. If the way a car is created changes, we only change the factory.

## Bridge

### Are we already using it?

No. Volvo240 and Saab95 are one inheritance hierarchy, and we have no second hierarchy that varies independently of it.

### Can we improve by using it?

No. We could separate the engine from the car (Car → Engine, with two different engineypes, TurboEngine and TrimEngine), but Bridge is useful when two things need to vary independently. But here each subclass of car only has one type of engine.

### New design
![img_1.png](img_1.png)
