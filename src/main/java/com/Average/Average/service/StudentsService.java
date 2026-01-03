package com.Average.Average.service;

import com.Average.Average.model.Students;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Component
@Service
public class StudentsService {

    List<Students> students = new ArrayList<>();

    public void setStudents(Students students) {
        this.students = Collections.singletonList(students);
    }

    public List<Students> getStudents() {
        return students;
    }

    public double calculateAverage()
    {
        int sum = 0 ;
        for (Students s: students)
        {
            sum += s.getMarks();
        }
        System.out.println(students.size());
        return students.isEmpty() ? 0 :(double) sum / students.size();
    }

    public Students findTopper ()
    {
        Students topper = null;
        int max = Integer.MIN_VALUE;
        for (Students s :students)
        {
            if (s.getMarks() > max)
            {
                max = s.getMarks();
                topper = s;

            }
        }
        return topper;
    }
    public List<Students> sortByMarks()
    {
        students.sort(Comparator.comparing(Students::getMarks).reversed());
        return students;
    }


}
