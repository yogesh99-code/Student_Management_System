package com.app.student_management_system;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>
{
   
    List<Student> findByNameContainingIgnoreCase(String name);
    
    List<Student> findByDepartmentContainingIgnoreCase(String department);
    
    List<Student> findByCityContainingIgnoreCase(String city);
}