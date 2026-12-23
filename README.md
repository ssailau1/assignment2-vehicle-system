# Vehicle Management System (Assignment 2)
## Project Overview
Java console application demonstrating Object-Oriented Programming principles: abstract classes, inheritance, method overriding, composition, and aggregation with Vehicle, Car, Motorcycle, Truck, Driver, and Main.

## Class Hierarchy
Vehicle (abstract): protected String brand, protected int year, private Driver driver, abstract startEngine() / stopEngine(), concrete displayInfo().

Car, Motorcycle, Truck: extend Vehicle, chain constructors via super(brand, year), override startEngine() and stopEngine().

Driver: stores name and licenseNumber, provides displayDriverInfo(). One Driver instance can be assigned to multiple vehicles (aggregation), while each vehicle holds a Driver reference checked for null.

## Compile and Run
cd src
javac *.java
java Main

## Screenshots
![Program Output](docs/screenshots/output-truck.png)
## Reflection
Inheritance and abstraction removed duplicated fields and allowed processing different vehicle types through one array and loop. Method overriding made engine behavior specific to each class.

Keeping driver private with null checks avoided accidental changes and NullPointerException.