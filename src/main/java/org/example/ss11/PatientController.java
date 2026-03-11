package org.example.ss11;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/patients")
public class PatientController {

    @PostMapping
    public String addPatient(@RequestBody Patient patient) {

        // log INFO
        log.info("Received patient: {}", patient.getName());

        // log WARN nếu tuổi >120
        if (patient.getAge() > 120) {
            log.warn("Patient age is suspicious: {} - {}",
                    patient.getName(),
                    patient.getAge());
        }

        return "Patient added successfully";
    }
}