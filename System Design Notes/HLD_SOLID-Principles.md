# SOLID Principal #
SOLID is a set of 5 principles used to write clean, maintainable and flexible code . It helps us design classes so that changes are easier and code is easier is understand.

## S:Single Responsibility Principle ##
A class should only have a single reason to change or do only one thing. It does not mean a class should only have 1 method . It means it should only one functionality.

## O:Open-Close Principle ##
A class should open for extension but closed for modification. It means the class should be abled to add new functionality without changing the existing code.

## L:Liskov Substitution Principle ##
A child class should be usable wherever it's parent class is expected, without breaking the program's behavior. In this maybe the classes are implementing the interface or extending the abstract but the classes are obliged to override methods properly.

## I: Interface Segregation Principle ##
A class should not be forced to implement their parent's methods unnecessarily.

## D: Dependency Inversion Principle ##
High level classes(classes with business class or service class that tells what should be done ) should depend on the interfaces or abstractions rather than directly implementing on the lower level classes (specific implementation classes that tells how it should be done). 

*NOTE*: It is not essential to follow SOLID principle , it is not a rule rather than ideology how application's system should be made. These are very specific to the people making it.
