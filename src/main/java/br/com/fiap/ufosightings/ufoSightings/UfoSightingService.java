package br.com.fiap.ufosightings.ufoSightings;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UfoSightingService {

    private final UfoSightingRepository ufoSightingRepository;

    public UfoSightingService(UfoSightingRepository ufoSightingRepository) {
        this.ufoSightingRepository = ufoSightingRepository;
    }

    public List<UfoSighting> getAllUfoSighting() {
        return ufoSightingRepository.findAll();
    }

    public UfoSighting save(UfoSighting ufoSighting) {
        return ufoSightingRepository.save(ufoSighting);
    }
}
