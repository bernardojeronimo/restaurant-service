# Restaurant Service

This repository contains the Restaurant Service, one of the microservices in the Restaurant Project —
a distributed system composed of multiple Spring Boot services that work together to manage an online restaurant.

Each microservice runs in its own container, communicating with others via REST APIs.

## Responsibility
Manages restaurants, menus, and availability slots.

## Setup Store network

````
docker network create restaurant-network
````