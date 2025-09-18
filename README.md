# Shopping BE

A simple Java application built with spring boot, to show how REST APIs can be developed with this framework.

## Running the application

Currently set to run with Java 23. To run in docker, along with tests on the build, run:

`docker compose up`

## Specifications

Its a simple CRUD for `shoppingItems`, the model is specified at `model/ShoppingItem.java`. At this point, no custom validations are applied.

a resource `shopping-items.json` is used to populate the DB on startup. `h2` in memory DB is used on this project.

