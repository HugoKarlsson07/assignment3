# Task 2: Model-View-Controller

**The user interface you were given in Assignment 2 was an attempt to implement the Model-View-Controller Pattern, but where the partition between model, view, controller and application wasn't well considered. To speak plainly, it was garbage.**

### Which deviations from the MVC ideal can you identify in the original user interface? What should should have been smarter, dumber or thinner?

- Missing model. This needs to be smarter. 

**CarController**

- Holds the list of cars (ArrayList<Car> cars). This needs to be thinner. It’s the models state. 

- Runs the timer and moves every car each tick. It’s the model’s logic and should be thinner. 

- Reaches into the view (frame.drawPanel.moveit(x, y), repaint()). The view should observe and update itself. 

- Applies gas to each car in its own loop. It should only tell the model to gas. Should be thinner. 

**CarView** 

- Creates its own DrawPanel and needs the whole concrete controller. Should be dumber. 

- Stores gasAmount itself, duplicating what the spinner already holds. Should be dumber. 

**DrawPanel** 

- Stores the car's position (volvoPoint). Position belongs in the model and this should be dumber. 

- Handles exactly one hard-coded Volvo, including loading its image. It should draw whatever the model contains. 

**CarApplication** 

- Wires things by setting fields (cc.frame = ...), creating a two-way dependency between controller and view. 



### Which of these deviations did your new design in Assignment 2 address? Which did they not address?

**Addressed**

- There was no model. We added World, which owns the cars and the simulation logic. 

- The controller held the list of cars. The list now lives in World. 

- The controller moved the cars and applied gas to each one. World now does this in tick() and gas(), and the controller only passes on commands. 

- The controller ran the simulation loop. In our design, TimerListener is a separate class that calls World.tick(). 

- The controller updated the view directly. World now notifies its observers through WorldObserver, and DrawPanel repaints itself. 

- The controller and view depended on each other. Now only CarView knows about CarController. 

- DrawPanel stored the car's position. Positions are now only stored in the model. 

- DrawPanel handled one hard-coded Volvo and loaded its image. It now draws all cars in World, and ImageLoader handles the images. 

**Not addressed**

- The view isn't dumb enough. CarView still depends on the concrete CarController and decides which method each button calls. 

- The view still stores gasAmount, even though the spinner already holds that value. 

- The view has full access to the model. DrawPanel gets the whole World, so it could change it, although it only needs to read positions. 

- The application still does more than wiring. It decides where the Saab starts, which belongs in the model. 



### Formulate a new design that is an improvement with respect to MVC, and update your UML diagram to reflect these changes.

- Dumber view: CarView no longer knows about CarController. It only offers methods such as onGas() and onBrake(), and the controller registers what should happen on each click. 

- No duplicated state in the view: we remove gasAmount. The controller asks getGasAmount(), which reads the spinner directly. 

- Read-only access to the model: DrawPanel no longer depends on World, but on a ReadableWorld interface that returns Drawable objects (position and model name). It can draw the cars but not change them. 

- Smarter model: World.addCar() decides where each car starts, so the application only creates objects and connects them. 

### New design
 ![img.png](img.png)