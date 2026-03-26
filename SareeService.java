package com.api.service;

import com.api.model.Saree;
import com.api.repository.SareeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SareeService {

    private final SareeRepository sareeRepository;

    public SareeService(SareeRepository sareeRepository) {
        this.sareeRepository = sareeRepository;
    }

    public List<Saree> getAllSarees(){
        return sareeRepository.findAll();
    }

    public Saree saveSaree(Saree saree) {
        return sareeRepository.save(saree);
    }
}
