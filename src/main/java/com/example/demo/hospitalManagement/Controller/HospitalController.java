package com.example.demo.hospitalManagement.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class HospitalController {
    @GetMapping("/doctors")
    public String getDoctors() {
        return "Working";
    }

//    private final DoctorService doctorService;
//
//    @GetMapping("/doctors")
//    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors() {
//        return ResponseEntity.ok(doctorService.getAllDoctors());
//    }

}

