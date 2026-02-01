Assignment 4 – SOLID Planet Project
About Project

This project is an improved version of Assignment 3.
I refactored my project to follow SOLID principles and better architecture.

The project works with planets and stores them in a PostgreSQL database.

What You Can Do

Create planets

View all planets

Validate input data

Sort planets

Inspect classes using reflection

Project Structure
controller -> service -> repository -> database


Controller gets user commands

Service checks logic and validation

Repository works with database

SOLID

Each class has one job

Code is separated into layers

Controllers use service interfaces

Services use repository interfaces

Main Entity

Planet

Planet has:

id

name

hazard level

Planet extends BaseEntity.

Interfaces

CrudRepository<T> – for CRUD operations

PlanetService – service interface

Validatable – checks if object is valid

Generics

Used in CrudRepository<T> and SortingUtils.

Lambda

Planets are sorted by name using lambda.

Reflection

ReflectionUtils prints:

class name

fields

methods

Database

PostgreSQL

Table:

planets(id, name, hazard_level)

How To Run

Create database in PostgreSQL

Run schema.sql

Set database credentials in DatabaseConnection

Run Main.java

Screenshots

Screenshots are in:

docs/screenshots

What I Learned

I learned how to use SOLID principles, interfaces, generics, lambdas, and reflection.
I also learned how to structure a project properly.
