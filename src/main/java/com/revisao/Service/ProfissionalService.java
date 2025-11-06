package com.revisao.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.revisao.Entity.Profissional;
import com.revisao.Repository.ProfissionalRepository;

	
	@Service
	public class ProfissionalService {

	    private final ProfissionalRepository profissionalRepository;

	    @Autowired
	    public ProfissionalService(ProfissionalRepository profissionalRepository) {
	        this.profissionalRepository = profissionalRepository;
	    }

	    
	    public List<Profissional> getAllProfissionais() {
	        return profissionalRepository.findAll();
	    }
	    
	    public Profissional getProfissionalById(Long id) {
	        Optional<Profissional> profissional = profissionalRepository.findById(id);
	        return profissional.orElse(null);
	    }

	   
	    public Profissional salvarProfissional(Profissional profissional) {
	        return profissionalRepository.save(profissional);
	    }

	    
	    public Profissional updateProfissional(Long id, Profissional updatedProfissional) {
	        Optional<Profissional> existingProfissional = profissionalRepository.findById(id);
	        if (existingProfissional.isPresent()) {
	            updatedProfissional.setId_prof(id);
	            return profissionalRepository.save(updatedProfissional);
	        }
	        return null;
	    }

	   
	    public boolean deleteProfissional(Long id) {
	        Optional<Profissional> existingProfissional = profissionalRepository.findById(id);
	        if (existingProfissional.isPresent()) {
	            profissionalRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	}

