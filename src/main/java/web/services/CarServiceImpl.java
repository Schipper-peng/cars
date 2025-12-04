package web.services;

import org.springframework.stereotype.Service;
import web.Car;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class CarServiceImpl implements CarService {
    private final  List<Car> cars =  Arrays.asList(
        new Car("BMV", "black", 300000),
        new Car("MAZDA", "blue", 30000),
        new Car("NIVA", "white", 3000),
        new Car("FERRARI", "red", 500000),
        new Car("MB", "silver", 150000)
    );
    @Override
    public List<Car> getCars(int count) {

        return cars.stream()
                .limit(Math.max(0, count))
                .collect(Collectors.toList());
    }

}
