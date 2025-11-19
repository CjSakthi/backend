package com.example.Course.Registration.System.Service;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegister;
import com.example.Course.Registration.System.repostri.CourseRepo;
import com.example.Course.Registration.System.repostri.RegistorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;


    public List<Course> avilablecourses() {
        return courseRepo.findAll();
    }

    @Autowired
    RegistorRepo registorRepo;

    public List<CourseRegister> registerstudents() {
        return registorRepo.findAll();
    }


    public String registercourse(String name, String email, String coursename) {
        CourseRegister courseRegister=new CourseRegister(email,name,coursename);
         registorRepo.save(courseRegister);
         return "ok";
    }
}
