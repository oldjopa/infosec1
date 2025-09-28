package org.oldjopa.infosec1.controller;

import org.oldjopa.infosec1.model.NumberEntity;
import org.oldjopa.infosec1.repository.NumberRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api")
public class DataController {

    private final NumberRepository numberRepository;

    public DataController(NumberRepository numberRepository) {
        this.numberRepository = numberRepository;
    }

    @PostMapping("/data")
    public NumberEntity saveNumber(@RequestBody Map<String, Integer> req) {
        Integer value = req.get("value");
        if (value == null) {
            throw new IllegalArgumentException("value required");
        }
        return numberRepository.save(new NumberEntity(value));
    }

    @GetMapping("/data")
    public List<NumberEntity> getAllNumbers() {
        return numberRepository.findAll();
    }
}