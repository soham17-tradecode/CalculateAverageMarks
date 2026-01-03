package com.Average.Average.controller;

import com.Average.Average.model.Students;
import com.Average.Average.service.StudentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class Controller {
    @Autowired
    StudentsService s;

    @PostMapping
    public String addS(@RequestBody Students students)
    {
        s.setStudents(students);
        return  "Students added";
    }

    @GetMapping
    public List<Students> getAllStudents()
    {
        return s.getStudents();
    }

    @GetMapping("/avg")
    public double getAvg()
    {
        return s.calculateAverage();
    }

    @GetMapping("/top")
    public Students gettop()
    {
        return s.findTopper();
    }

    @GetMapping("/sort")
    public List<Students> getSort()
    {
        return s.sortByMarks();
    }


}
