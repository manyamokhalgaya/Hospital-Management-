package com.example.demo.hospitalManagement;

import com.example.demo.hospitalManagement.entity.Appointment;
import com.example.demo.hospitalManagement.entity.Insurance;
import com.example.demo.hospitalManagement.entity.Patient;
import com.example.demo.hospitalManagement.repository.AppointmentRepository;
import com.example.demo.hospitalManagement.service.AppointmentService;
import com.example.demo.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentRepository appointmentRepository;

    @Test
    public void testInsurance(){
        Insurance insurance=Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030,12,12))
                .build();

        Patient patient=insuranceService.assignInsurnaceToPatient(insurance,1L);
        System.out.println(patient);

        var newPatient = insuranceService.disassociateInsurnaceFromPatient(patient.getId());

        System.out.println(newPatient);


    }
    @Test void testCreateAppointment(){
        Appointment appointment= Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,1,14,0,0))
                .reason("Cancer")
                .build();

//        var newAppointment = appointmentService.createNewAppointment(appointment, 1L, 2L);
//
//        System.out.println(newAppointment);
//
//        var updatedAppointment= appointmentService.reAssignAppointmentToAnotherDoctor(newAppointment.getId(), 3L);
//        System.out.println(updatedAppointment);
    }
}
