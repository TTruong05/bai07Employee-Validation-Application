package org.example.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Employee {

    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, message = "Tên phải ít nhất 5 ký tự")
    private String name;

    @Min(value = 100, message = "Lương tối thiểu là 100")
    private int salary;

    @Email(message = "Email không hợp lệ")
    private String email;

    private String position;

    // Getters và Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}
