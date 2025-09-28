package org.example.repository;

import org.example.model.Passenger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PassengerRepositoryImpl implements PassengersRepository {
    private final Map<Integer, Passenger> passengers = new HashMap<>();


    @Override
    public List<Passenger> getAll() {
        return passengers.values().stream().toList();
    }

    @Override
    public Passenger getById(Integer id) {
        return passengers.get(id);
    }

    @Override
    public Passenger save(Passenger item) {
        return passengers.putIfAbsent(item.getId(), item);
    }

    @Override
    public Passenger update(Integer integer, Passenger item) {
        return passengers.replace(integer, item);
    }

    @Override
    public Passenger delete(Integer integer) {
        return passengers.remove(integer);
    }
}
