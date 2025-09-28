package org.example.storage;

import org.example.model.Passenger;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.stream.Stream;

public class PassengerStorageCsv implements  PassengerStorage{

    @Override
    public List<Passenger> readFromFile(File file) {
        if (!file.exists() || !file.isFile() || !file.canRead()){
            throw new RuntimeException("El fichero no existe, no es un fichero o no se puede leer");
        }
        try {
            return Files.lines(file.toPath()).skip(1)
                    .map(line -> line.split(","))
                    .map(this::trimArray)
                    .map(this::createPassanger)
                    .toList();
        }
        catch (IOException e){
            System.out.println("error al read from file");
        }
        return List.of();
    }

    @Override
    public void writeToFile(File file, List<Passenger> pasanger) {

    }

    private String[] trimArray(String[] array) {
        return Stream.of(array).map(String::trim).toArray(String[]::new);
    }

    private Passenger createPassanger(String[] data){
        return new Passenger(
                Integer.parseInt(data[0]),
                Integer.parseInt(data[1]),
                Integer.parseInt(data[2]),
                data[5],
                data[6].isEmpty() ? 18.00 : Double.parseDouble(data[6]),
                (data.length > 12) ? data[12].charAt(0) : ' ');
    }
}
