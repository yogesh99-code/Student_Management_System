package com.app.student_management_system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.student_management_system.*;
import java.util.List;

@Service
public class ServiceClass {

    @Autowired
    StudentRepo repo;

    
   
    public void saveStudent(Student student)
    {
        repo.save(student);
    }

    public void updateStudent(Student student)
    {
        repo.save(student);
    }

   
    public Student getStudentById(int id)
    {
        return repo.findById(id).orElse(null);
    }
    
    
    
    public List<Student> getAllStudents()
    {
        return repo.findAll();
       
    }
    
    
    public void deleteStudent(int id)
    {
        repo.deleteById(id);
    }
    
   
    public List<Student> searchByName(String name)
    {
        return repo.findByNameContainingIgnoreCase(name); 
    }
    
    public List<Student> findByDepartment(String department)
    {
        return repo.findByDepartmentContainingIgnoreCase(department);
    }
    
    public List<Student> findByCity(String city)
    {
        return repo.findByCityContainingIgnoreCase(city);
    }

}