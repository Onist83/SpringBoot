package com.stineau.spring_boot;

import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository repository;

    public SoftwareEngineerService(SoftwareEngineerRepository repository) {
        this.repository = repository;
    }

    public List<SoftwareEngineer> getAllSoftwareEngineers() {
        return repository.findAll();
    }

    public SoftwareEngineer getSoftwareEngineerById(Integer id) {
        return repository.findById(id)
                .orElseThrow(
                        () -> new IllegalArgumentException("Software Engineer with id" + id + "not found")
                );
    }

    public void createANewSoftwareEngineer(SoftwareEngineer softwareEngineer) {
        repository.save(softwareEngineer);
    }

    public void updateSoftwareEngineer(SoftwareEngineer update) {
        getSoftwareEngineerById(update.getId());
        repository.save(update);

    }

    public List<SoftwareEngineer> addSoftwareEngineers(List<SoftwareEngineer> softwareEngineers) {
        return repository.saveAll(softwareEngineers);
    }

    public void partialUpdateSoftwareEngineer(Integer id, Map<String, Object> updates) {
        findSoftwareEngineerById(id)
            .map(softwareEngineer -> {
            updates.forEach((key, value) -> {
                switch (key) {
                    case "name": softwareEngineer.setName((String) value); break;
                    case "techStack": softwareEngineer.setTechStack((String) value); break;
                    default:
                        throw new IllegalArgumentException("Invalid field: " + key);
                }
            });
            return repository.save(softwareEngineer);
        });
    }


    private Optional<SoftwareEngineer> findSoftwareEngineerById(Integer id) {
        return Optional.ofNullable(repository.findById(id)
                .orElseThrow(
                        () -> new IllegalArgumentException("Software Engineer with id" + id + "not found")
                ));
    }

    public void partialUpdateSoftwareEngineerV2(Integer id, Map<String, Object> updates) {
        SoftwareEngineer engineerToUpdate = findSoftwareEngineerById(id).get();
        updates.forEach((key, value) -> {
            Field filed = ReflectionUtils.findField(SoftwareEngineer.class, key);
            if (filed != null) {
//                ReflectionUtils.makeAccessible(filed); idem que ligne 74
                filed.setAccessible(true);
                ReflectionUtils.setField(filed, engineerToUpdate, value);
            }
        });
        repository.save(engineerToUpdate);
    }

    public void deleteSoftwareEngineer(Integer id) {
        repository.deleteById(id);
    }

}
