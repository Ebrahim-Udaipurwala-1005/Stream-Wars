package de.tum.cit.fop;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class DataScience {

    private DataScience() {
    }

    //TODO 1: Implement outputFlightInformation
    public static String outputFlightInformation(Stream<Flight> flightStream, String flightNumber) {
        return flightStream.filter(flight -> flight.getFlightNumber().equals(flightNumber)).findFirst().map(Flight::toString).orElse("The flight with FlightNumber " + flightNumber + " does not exist");
    }

    //TODO 2: Implement getFuelDemandOfAirline
    public static int getFuelDemandOfAirline(Stream<Flight> flightStream, Airline airline) {
        return flightStream
                .filter(flight -> flight.getAircraftData().getAirline().equals(airline))
                .mapToInt(flight -> flight.getAircraftData().getFuel())
                .sum();
    }

    //TODO 3: Implement getAverageDurationOfAllFlights
    public static double getAverageDurationOfAllFlights(Stream<Flight> flightStream) {
        return flightStream
                .mapToInt(Flight::getDuration)
                .average()
                .orElse(0.0);
    }

    //TODO 4: Implement getFlightCountPerAirline
    public static Map<Airline, Long> getFlightCountPerAirline(List<Flight> flightList) {
        return flightList.stream()
                .collect(Collectors.groupingBy(flight -> flight.getAircraftData().getAirline(), Collectors.counting()));
    }

    //TODO 5: Implement getCountOfSchengenFlights
    public static long getCountOfSchengenFlights(Stream<Flight> flightStream) {
        return flightStream.filter(Flight::isSchengen).count();
    }

    //TODO 6: Implement getAverageNumberOfPassengersPerNonSchengenFlight
    public static double getAverageNumberOfPassengersPerNonSchengenFlight(Stream<Flight> flightStream) {
        return flightStream.
                filter(flight -> !flight.isSchengen())
                .mapToInt(flight -> flight.getAircraftData().getNumberOfPassenger())
                .average()
                .orElse(0.0);
    }

    //TODO 7: Implement getAllDestinationsNotInSchengenAreaAsList
    public static List<String> getAllDestinationsNotInSchengenAreaAsList(Stream<Flight> flightStream) {
        return flightStream
                .filter(flight -> !flight.isSchengen())
                .map(flight -> flight.getDestination())
                .sorted()
                .distinct()
                .collect(Collectors.toList());
    }

    //TODO 8: Implement getCalculatedArrivalTime
    public static Map<String, LocalDateTime> getCalculatedArrivalTime(Stream<Flight> flightStream) {
        return flightStream
                .collect(Collectors.toMap (
                        Flight::getFlightNumber,
                        flight -> flight.getDate().plusMinutes(flight.getDuration())
                        ));
    }

    // TODO 9: Implement getFlightCountPerAircraftType
    public static Map<AircraftType, Long> getFlightCountPerAircraftType(List<Flight> flightList) {

        return flightList.stream()
                .collect(Collectors.groupingBy(flight -> flight.getAircraftData().getAircraft(), Collectors.counting()));
    }

    //TODO 10: Implement getDestinationsWithinGateRange
    public static List<String> getDestinationsWithinGateRange(Stream<Flight> flightStream, String gateFrom, String gateTo) {
        String gatePrefix = gateFrom.substring(0, 1);
        int gateFromNumber = Integer.parseInt(gateFrom.substring(1));
        int gateToNumber = Integer.parseInt(gateTo.substring(1));

        return flightStream
                .filter(flight -> {
                    String gate = flight.getDepartureGate();
                    if (!gate.startsWith(gatePrefix)) {
                        return false;
                    }
                    int gateNumber = Integer.parseInt(gate.substring(1));
                    return gateNumber >= gateFromNumber && gateNumber <= gateToNumber;
                })
                .map(Flight::getDestination)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    //TODO 11: Implement getAvgNumberOfPassengersPerDestination
    public static Map<String, Integer> getAvgNumberOfPassengersPerDestination(List<Flight> flightList) {
        return flightList.stream()
                .collect(Collectors.groupingBy(
                        Flight::getDestination,
                        Collectors.averagingInt(flight -> flight.getAircraftData().getNumberOfPassenger())
                ))
                .entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (int)Math.floor(entry.getValue())
                ));
    }

    //TODO 12: Implement getAllFlightsFromGate
    public static Map<String, Set<Flight>> getAllFlightsFromGate(List<Flight> flightList) {
        return flightList.stream()
                .collect(Collectors.groupingBy(
                Flight::getDepartureGate,
                        Collectors.toSet()
                        ));
    }

}
