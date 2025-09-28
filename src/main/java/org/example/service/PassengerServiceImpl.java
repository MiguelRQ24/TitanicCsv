package org.example.service;

import org.example.model.Passenger;
import org.example.repository.PassengersRepository;
import org.example.storage.PassengerStorage;

import java.io.File;
import java.util.List;

public class PassengerServiceImpl implements PassengerService{

    private final PassengerStorage storage;
    private final PassengersRepository repository;

    public PassengerServiceImpl(PassengerStorage storage, PassengersRepository repository) {
        this.storage = storage;
        this.repository = repository;
    }

    @Override
    public List<Passenger> readFromFile(String filePath) {
        return storage.readFromFile(new File(filePath));
    }

    @Override
    public void writeToFile(String filePath, List<Passenger> passengers) {

    }

    @Override
    public void importFromFile(String filePath) {
        List<Passenger> passengers = readFromFile(filePath);
        passengers.forEach(repository::save);
    }

    @Override
    public void exportToFile(String filePath) {

    }

    @Override
    public List<Passenger> getAll() {
        return repository.getAll();
    }

    @Override
    public Passenger getById(int id) {
        return repository.getById(id);
    }

    @Override
    public Passenger save(Passenger passenger) {
        return repository.save(passenger);
    }

    @Override
    public Passenger update(int id, Passenger passenger) {
        return repository.update(id, passenger);
    }

    @Override
    public Passenger delete(int id) {
        return repository.delete(id);
    }
}
