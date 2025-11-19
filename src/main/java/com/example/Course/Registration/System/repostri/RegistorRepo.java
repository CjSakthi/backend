package com.example.Course.Registration.System.repostri;

import com.example.Course.Registration.System.model.CourseRegister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistorRepo extends JpaRepository<CourseRegister,Integer> {
}
