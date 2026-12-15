# Campus Vert: Electric Fleet Management

Console application in Java that manages a campus fleet of shared electric
vehicles (scooters, e-bikes, shared cars, e-motorbikes). Built as an
object-oriented programming project at ISTIC, University of Carthage.

## Features
- Class hierarchy with inheritance and polymorphism: each vehicle type has its
  own tarif, battery consumption and breakdown alert.
- Business rules enforced in the code: battery always between 0 and 100 %,
  vehicle availability, unique identifiers and maximum capacity per station.
- Trip simulation kilometer by kilometer: a breakdown below 5 % stops the trip,
  bills nothing and sends the alert of the right type.
- Day and night pricing, computed with integers only (no rounding errors).
- Console menu for agents: display the fleet, rent a vehicle, recharge,
  theoretical revenue, maintenance.
- A new vehicle type can be added without changing the station.

## Design
Main classes: `Vehicule` (parent), `Trottinette`, `VeloElectrique`,
`VoiturePartagee`, `MotoElectrique`, `Station`, `Menu`.
The UML diagram is in `UML_CampusVert_final.pdf`.

## Run
Open the project in IntelliJ IDEA and run `campusvert.Menu`.

## Author
Mohamed B.
