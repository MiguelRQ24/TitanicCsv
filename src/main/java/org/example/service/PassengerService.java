package org.example.service;

import org.example.model.Passenger;

import java.util.List;

public interface PassengerService {
    
    List<Passenger> readFromFile(String filePath);

    void writeToFile(String filePath, List<Passenger> passengers);

    void importFromFile(String filePath);

    void exportToFile(String filePath);

    List<Passenger> getAll();

    Passenger getById(int id);

    Passenger save(Passenger passenger);

    Passenger update(int id, Passenger passenger);

    Passenger delete(int id);
}
