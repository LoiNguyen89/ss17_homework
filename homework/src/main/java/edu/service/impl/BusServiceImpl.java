package edu.service.impl;

import edu.model.entity.Bus;
import edu.repo.BusRepository;
import edu.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusServiceImpl implements BusService {
    @Autowired
    private BusRepository busRepository;

    @Override
    public Bus save(Bus bus) {
        return busRepository.save(bus);
    }


    @Override
    public List<Bus> findAll() {
        return busRepository.findAll();
    }

    @Override
    public boolean deleteById(Long id) {
        if (busRepository.existsById(id)) {
            busRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Bus findById(Long id) {
        return busRepository.findById(id).get();
    }


    @Override
    public Bus edit(Bus bus) {

        return busRepository.findById(bus.getId())
                .map(existingBus -> {
                    existingBus.setLicensePlate(bus.getLicensePlate());
                    existingBus.setCapacity(bus.getCapacity());
                    existingBus.setSeat(bus.getSeat());
                    return busRepository.save(existingBus);
                })
                .orElseThrow(() -> new RuntimeException("Bus không tồn tại"));
    }
}
