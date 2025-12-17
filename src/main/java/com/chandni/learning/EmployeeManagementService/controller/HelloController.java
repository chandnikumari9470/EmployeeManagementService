package com.chandni.learning.EmployeeManagementService.controller;

import com.chandni.learning.EmployeeManagementService.Constants;
import com.chandni.learning.EmployeeManagementService.Day;
import com.chandni.learning.EmployeeManagementService.model.Employee;
import com.chandni.learning.EmployeeManagementService.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@RestController
@Controller
public class HelloController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping(Constants.API)
    public String index() {
        System.out.println("Inside controller inderx() method ");
        return "Greetings from Spring Boot!";
    }
    @GetMapping(Constants.API_HOME)
    public String home() {
        System.out.println("Inside controller home() method ");
        return "home";
    }

    @GetMapping(Constants.API_GET_ALL)
    public @ResponseBody Iterable<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @PostMapping(path=Constants.API_ADD) // Map ONLY POST Requests
    public @ResponseBody String addNewUser (@RequestBody Employee myObject) {
        // @ResponseBody means the returned String is the response, not a view name
        // @RequestParam means it is a parameter from the GET or POST request
        System.out.println(Day.SUNDAY);
        employeeRepository.save(myObject);
        return "Saved";
    }


    @GetMapping(Constants.API_FIND)
    public Iterable<Employee> getAllEmployee2(){
       Iterable<Employee> e= employeeRepository.findAll();
        return e;
    }


    @PostMapping(Constants.API_ADD_NEW)
    public String addNewEmployee(@RequestBody Employee e){
        employeeRepository.save(e);
        return "success";
    }


    @GetMapping(Constants.API_EMP)
    public List<Employee> getUser(@RequestParam(name = Constants.NAME) String name) {
        List<Employee> e = employeeRepository.findEmployeeByName(name);
        if(e.size()>0){
            return e;
        }else{
            return new ArrayList<Employee>();
        }
    }




}