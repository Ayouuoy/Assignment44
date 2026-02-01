# Assignment 4 –  SOLID Architecture & Advanced OOP Features 

- About Project

This project is a refactored version of Assignment 3.  
I refactored my project to follow SOLID principles..

It demonstrates SOLID principles and advanced OOP features using a Planet Management System(Inspired by Lethal Company).
The system allows creating and retrieving planets from a PostgreSQL database.

## What You Can Do

 Create planets  
 View all planets  
 Validate input data  
 Sort planets  
 Inspect classes using reflection  

## Project Structure

- Controller gets user commands  
- Service checks logic and validation  
- Repository works with database  

## SOLID

- Each class has one responsibility  
- Code is separated into layers  
- Controllers use service interfaces  
- Services use repository interfaces  

## Main Entity

Planet

Planet has:
- id  
- name  
- hazard level  

Planet extends Entity.


## Interfaces

- CrudRepository<T> – for CRUD operations  
- PlanetService – service interface  
- Validatable – checks if object is valid  


## Generics

Used in CrudRepository<T> and SortingUtils.

## Lambda

Planets are sorted by name using lambda expression.


## Reflection

ReflectionUtils prints:
- class name  
- fields  
- methods  


## Database

PostgreSQL

Tables:

planets(id, name, hazard_level)
missions
salvage_items

## How To Run

1. Create database in PostgreSQL  
2. Run schema.sql  
3. Set database credentials in DatabaseConnection  
4. Run Main.java  


## Screenshots

Screenshots are in:

docs/screenshots


## What I Learned

I learned how to use SOLID principles, interfaces, generics, lambdas, and reflection.  
I also learned how to structure a project properly.
