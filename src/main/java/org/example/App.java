package org.example;

import org.example.model.Passenger;
import org.example.repository.PassengerRepositoryImpl;
import org.example.service.PassengerService;
import org.example.service.PassengerServiceImpl;
import org.example.storage.PassengerStorageCsv;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        System.out.println( "Hi passengers!");

        PassengerService service = new PassengerServiceImpl( new PassengerStorageCsv(), new PassengerRepositoryImpl());

        service.importFromFile("data/Titanic-Dataset.csv");

        List<Passenger> passengers = service.getAll();

        //Sobrevivieron
        Integer supervivientes = Math.toIntExact(passengers.stream().filter(passenger -> passenger.getSurvided() == 1).count());
        System.out.println("Sobrevivieron " + supervivientes + " pasajeros");
            //Clase
            passengers.stream()
                .collect(Collectors.groupingBy(passenger -> passenger.getPassangerClass())).entrySet()
                .forEach(entry -> System.out.println(
                        "De clase "+ entry.getKey() + " han sobrevivido " +
                        entry.getValue().stream().filter(passenger -> passenger.getSurvided() == 1).count()) );

            //sexo
            passengers.stream()
                .collect(Collectors.groupingBy(passenger -> passenger.getSex())).entrySet()
                .forEach(entry -> System.out.println(
                        "Del sexo "+ entry.getKey() + " han sobrevivido " +
                        entry.getValue().stream().filter(passenger -> passenger.getSurvided() == 1).count()) );
        //puerto de embarque
        System.out.println("La perta de embarque mas usasda fue : " +
                passengers.stream()
                .collect(Collectors.groupingBy(Passenger::getEmbarked)).entrySet()
                .stream().max((entry, a) ->
                        Math.toIntExact(entry.getValue().stream().count() - a.getValue().stream().count())).get().getKey());
        passengers.stream()
                .collect(Collectors.groupingBy(Passenger::getEmbarked)).entrySet()
                .forEach(entry ->
                { if (entry.getKey().equals(' ')){ }
                  else {System.out.println(
                        "De los pasajeros que usaron la puerta de embarque "+ entry.getKey() + " han sobrevivido " +
                        entry.getValue().stream().filter(passenger -> passenger.getSurvided() == 1).count() +
                        " un " +
                        entry.getValue().stream().filter(passenger -> passenger.getSurvided() == 1).count() / supervivientes.doubleValue() * 100 +
                        "%"
                        );}
                } );
        //edad 12
        passengers.stream()
                .collect(Collectors.groupingBy(passenger -> passenger.getAge() >= 12)).entrySet()
                .forEach(entry -> {
                    if (entry.getKey()){
                        System.out.println("Los que tengan 12 o más años que han sobrevivido son:" +
                                entry.getValue().stream().filter(passenger -> passenger.getSurvided() == 1).count() +
                                " un " +
                                entry.getValue().stream().filter(passenger -> passenger.getSurvided() == 1).count() / Double.valueOf(entry.getValue().stream().count()) * 100 +
                                        "%"
                                );
                    } else {
                        System.out.println("Los menores de 12 años que han sobrevivido son:" +
                                entry.getValue().stream().filter(passenger -> passenger.getSurvided() == 1).count() +
                                " un " +
                                entry.getValue().stream().filter(passenger -> passenger.getSurvided() == 1).count() / Double.valueOf(entry.getValue().stream().count()) * 100 +
                                "%"
                        );
                    }
                });
    }
}
