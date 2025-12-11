package com.stineau.spring_boot;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("api/v1/software-engineers/")
public class SoftwareEngineerController {

    private final SoftwareEngineerService service;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.service = softwareEngineerService;
    }

//        @GetMapping("/hello")
//    public String helloWorld(){
//        return "Hello World";
//    }


    @GetMapping
    public List<SoftwareEngineer> gatAllSoftwareEngineers() {
        return service.getAllSoftwareEngineers();

//        return List.of(
//               new SoftwareEngineer(1, "Franck", "Java, Spring Boot"),
//               new SoftwareEngineer(2, "Jim", "PHP, nodeJS"),
//               new SoftwareEngineer(3, "Liz", "React, TalentCSS")
//
//        );
    }

    @GetMapping("/{id}")
    public SoftwareEngineer getSoftwareEngineerById(
            @PathVariable Integer id
    ) {
        return service.getSoftwareEngineerById(id);
    }

    @PostMapping
    public void addSoftwareEngineer(
        @RequestBody SoftwareEngineer softwareEngineer
    ){
        service.createANewSoftwareEngineer(softwareEngineer);
    }

    @PostMapping("/list")
    public List<SoftwareEngineer> addSoftwareEngineers(
            @RequestBody List<SoftwareEngineer> softwareEngineers
    )
        {
            return service.addSoftwareEngineers(softwareEngineers);
        }

    @PutMapping ("/{id}")
    public void  updateSoftwareEngineer(
            @PathVariable Integer id,
            @RequestBody SoftwareEngineer updatedSoftwareEngineer

    ){
        updatedSoftwareEngineer.setId(id);
        service.updateSoftwareEngineer(updatedSoftwareEngineer);
    }

    @PatchMapping("v1/{id}")
    public void partialUpdateSoftwareEngineer(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> updates
    )
    {
//        service.partialUpdateSoftwareEngineer(id, updates);
        service.partialUpdateSoftwareEngineerV2(id, updates);
    }

    @DeleteMapping("/{id}")
    public void deleteSoftwareEngineer(
            @PathVariable Integer id
    )
    {
        service.deleteSoftwareEngineer(id);
    }
}
