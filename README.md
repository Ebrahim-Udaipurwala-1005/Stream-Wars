# Stream Wars

This project is a solution to the "Stream Wars" exercise for the **INHN0002 Fundamentals of Programming** course, taught by Prof. Dr. Stefan Wagner. This assignment was a practical exercise in using the **Java Stream API** to analyze a dataset of airport departure information. The task was to implement a `DataScience` class that processes a `Stream<Flight>` to extract specific information without using traditional loops.

---

## Solution Overview

The solution models a simplified airport data analysis system. The data is provided as a CSV file, which is processed by a `CSVReading` class to generate a `Stream<Flight>` object. The core of the solution is the `DataScience` class, where various methods were implemented to analyze and extract information from this stream, demonstrating a mastery of stream operations.

---

## Implemented Functionalities

The `DataScience` class was implemented with a series of methods, each performing a specific data analysis task using Java Streams.

* **`getFuelDemandOfAirline(Stream<Flight>, Airline)`**: This method calculates the total fuel demand for a specified airline. It filters the stream to include only flights from the given airline and then sums up their fuel consumption.
* **`getAllDestinationsNotInSchengen(Stream<Flight>)`**: This method returns a `List<String>` containing the names of all unique flight destinations that are not within the Schengen Area.
* **`groupFlightsByAirline(Stream<Flight>)`**: This method returns a `Map` that groups flights by airline. The keys of the map are the `Airline` enum values, and the values are `List<Flight>` objects corresponding to that airline.
* **`groupFlightsByAircraftType(Stream<Flight>)`**: This method returns a `Map` that groups flights by the type of aircraft. The keys are `AircraftType` enum values, and the values are `List<Flight>` objects.
* **`findMostFrequentDepartureGate(Stream<Flight>)`**: This method finds and returns the departure gate that is used most frequently across all flights in the stream.
* **`getFlightsWithSameDestination(Stream<Flight>, String)`**: This method returns a `List<Flight>` of all flights that share a specific destination.
* **`isThereAnySchengenFlight(Stream<Flight>)`**: This method checks if at least one flight in the stream is a Schengen flight, returning a `boolean`.
* **`countAircraftTypesWithPassengerCountOver200(Stream<Flight>)`**: This method returns a `Map` that counts the number of each aircraft type that has carried more than 200 passengers.
