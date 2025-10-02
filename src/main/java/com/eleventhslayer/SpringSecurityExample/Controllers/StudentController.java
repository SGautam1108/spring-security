package com.eleventhslayer.SpringSecurityExample.Controllers;

import com.eleventhslayer.SpringSecurityExample.dto.StudentDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final List<StudentDTO> listOfStudents = new ArrayList<>(List.of(
            new StudentDTO("Shaurya", 1, 100),
            new StudentDTO("Lokesh", 1, 80),
            new StudentDTO("Seher", 1, 90)
    ));

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getStudents(){
        return new ResponseEntity<>(listOfStudents, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<StudentDTO> addStudent(@RequestBody StudentDTO newStudent){
        listOfStudents.add(newStudent);
        return new ResponseEntity<>(newStudent, HttpStatus.OK);
    }
}
