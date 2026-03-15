package com.gooddeeds.demo.deed;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeedService {

    @Autowired
    private DeedRepository deedRepository;

    public DeedService(DeedRepository deedRepository) {
        this.deedRepository = deedRepository;
    }

    public Iterable<Deed> getAllDeeds() {
        return deedRepository.findAll();
    }

    public Deed getDeedById(Long id) {
        return deedRepository.findById(id).orElse(null);
    }

    public Deed createDeed(Deed deed) {
        return deedRepository.save(deed);
    }

    public Deed updateDeed(Long id, Deed deed) {
        if (deedRepository.existsById(id)) {
            deed.setId(id);
            return deedRepository.save(deed);
        }
        return null;
    }

    public void deleteDeed(Long id) {
        deedRepository.deleteById(id);
    }

    public Iterable<Deed> filterDeeds(String title, String description, Boolean isCompleted, LocalDate dateFrom,
            LocalDate dateTo) {
        return deedRepository.findAll(DeedSpecification.filter(title, description, dateFrom, dateTo, isCompleted));
    }

}
