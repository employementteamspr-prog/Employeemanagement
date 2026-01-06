package com.examly.springapp.repository;

import com.examly.springapp.model.Appointment;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
