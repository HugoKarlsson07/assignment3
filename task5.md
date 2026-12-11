# Task 5 Extend the user interface

* Implement functionality to add and remove cars from the GUI (can you implement this without changing existing code)
* Create buttons to add car and remove car with the following functionality:
* Add car should either generate a random car or a given car
* Remove car should remove one car decide for yourself which one
* if there are no cars remove car should have no effect and if there are 10 cars, add car sohuld have no effect



### Can you implement this without changing existing code?

No not completely, Thanks to the observer setup and the CarFactory from task 2 and 3, DrawPanel, ImageLoader and CarFactory didnt need any changes. But we had to change world (a limit of 10 cars and a new removeCar()) amd add the two buttons to CarView and CarController

The World change cant be avoided, since the limit is a new rule in the model. The changes in CarView and CarController could have been avoided if we had put the new buttons in their own controller, since they only send input and dont show anythign from the model

