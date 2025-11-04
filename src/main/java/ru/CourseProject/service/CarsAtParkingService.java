package ru.CourseProject.service;

import org.springframework.stereotype.Service;
import ru.CourseProject.entity.Car;
import ru.CourseProject.entity.CarModel;

@Service
public interface CarsAtParkingService {
    Integer CalcAtParkingCarsById(String email);
    void SaveNewCarModel(Car car);
    CarModel MapToCarModel(Car car);
}
