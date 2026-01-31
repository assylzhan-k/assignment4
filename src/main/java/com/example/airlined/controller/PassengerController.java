package com.example.airlined.controller;

import com.example.airlined.model.Passenger;
import com.example.airlined.repository.PassengerDAO;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    private final PassengerDAO dao;

    public PassengerController(PassengerDAO dao) {
        this.dao = dao;
    }

    @GetMapping
    public List<Passenger> getAll() throws SQLException {
        return dao.getAllPassengers();
    }

    @PostMapping
    public String add(@RequestBody Passenger passenger) throws SQLException {
        dao.addPassenger(passenger);
        return "Passenger added";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) throws SQLException {
        dao.deletePassenger(id);
        return "Passenger deleted";
    }
}
