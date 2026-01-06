package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.service.MedicalRecordService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/medicalrecords")
public class MedicalRecordController {

}
