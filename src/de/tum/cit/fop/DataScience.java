package de.tum.cit.fop;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

public final class DataScience {

    private DataScience() {
    }

    //TODO 1: Implement outputFlightInformation
    public static String outputFlightInformation(Stream<Flight> flightStream, String flightNumber) {
        return flightStream
                .filter(flight -> flight.getFlightNumber().equalsIgnoreCase(flightNumber)) // Match flight number (case-insensitive)
                .findFirst() // Find the first flight matching the criteria
                .map(Flight::toString) // Convert the matching Flight object to its string representation
                .orElse("The flight with FlightNumber " + flightNumber + " does not exist."); // Return fallback message if no flight is found
    }

    //TODO 2: Implement getFuelDemandOfAirline
    public static int getFuelDemandOfAirline(Stream<Flight> flightStream, Airline airline) {

        return -1;
    }

    //TODO 3: Implement getAverageDurationOfAllFlights
    public static double getAverageDurationOfAllFlights(Stream<Flight> flightStream) {

        return -1;
    }

    //TODO 4: Implement getFlightCountPerAirline
    public static Map<Airline, Long> getFlightCountPerAirline(List<Flight> flightList) {

        return null;
    }

    //TODO 5: Implement getCountOfSchengenFlights
    public static long getCountOfSchengenFlights(Stream<Flight> flightStream) {

        return -1;
    }

    //TODO 6: Implement getAverageNumberOfPassengersPerNonSchengenFlight
    public static double getAverageNumberOfPassengersPerNonSchengenFlight(Stream<Flight> flightStream) {

        return -1;
    }

    //TODO 7: Implement getAllDestinationsNotInSchengenAreaAsList
    public static List<String> getAllDestinationsNotInSchengenAreaAsList(Stream<Flight> flightStream) {

        return null;
    }

    //TODO 8: Implement getCalculatedArrivalTime
    public static Map<String, LocalDateTime> getCalculatedArrivalTime(Stream<Flight> flightStream) {

        return null;
    }

    // TODO 9: Implement getFlightCountPerAircraftType
    public static Map<AircraftType, Long> getFlightCountPerAircraftType(List<Flight> flightList) {

        return null;
    }

    //TODO 10: Implement getDestinationsWithinGateRange
    public static List<String> getDestinationsWithinGateRange(Stream<Flight> flightStream, String gateFrom, String gateTo) {

        return null;
    }

    //TODO 11: Implement getAvgNumberOfPassengersPerDestination
    public static Map<String, Integer> getAvgNumberOfPassengersPerDestination(List<Flight> flightList) {

        return null;
    }

    //TODO 12: Implement getAllFlightsFromGate
    public static Map<String, Set<Flight>> getAllFlightsFromGate(List<Flight> flightList) {

        return null;
    }

}
