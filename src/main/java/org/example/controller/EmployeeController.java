package org.example.controller;

import org.example.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final List<Employee> employeeList = new ArrayList<>();

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeList);
        return "list";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "add";
    }

    @PostMapping
    public String addEmployee(@Valid @ModelAttribute Employee employee,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            // Nếu có lỗi validation, quay lại form với thông báo
            return "add";
        }

        // Tạo ID tự động
        employee.setId((long) (employeeList.size() + 1));
        employeeList.add(employee);

        return "redirect:/employees";
    }
}
