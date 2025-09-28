package org.example.storage;

import org.example.model.Passenger;

import java.io.File;
import java.util.List;

public interface PassengerStorage {

    List<Passenger> readFromFile(File file);

    void writeToFile(File file, List<Passenger> pasanger);

}
