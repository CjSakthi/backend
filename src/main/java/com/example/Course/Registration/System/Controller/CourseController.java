package com.example.Course.Registration.System.Controller;

import com.example.Course.Registration.System.Service.CourseService;
import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegister;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping("/Course")
    public List<Course> avilablecourses(){   //avilable courses
        return courseService.avilablecourses();
    }

//----------------------------------------------------------------------------------------------


    @GetMapping("/Course/register")
    public List<CourseRegister>registerstudents(){  //Enrolld students
        return courseService.registerstudents();
    }

    @PostMapping("Course/registration")
    public String registercourse(@RequestParam("name") String name,
                                 @RequestParam("email")String email,
                                 @RequestParam("coursename")String coursename){
         courseService.registercourse(name,email,coursename);
         return "Congratulations "+name+" Enrolled successfully for "+coursename;

    }
}
