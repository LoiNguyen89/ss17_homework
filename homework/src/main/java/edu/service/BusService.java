package edu.service;

import edu.model.entity.Bus;


import java.util.List;

public interface BusService {
    Bus save(Bus bus);

    Bus edit(Bus bus);

    List<Bus> findAll();

    boolean deleteById(Long id);

    Bus findById(Long id);
}
