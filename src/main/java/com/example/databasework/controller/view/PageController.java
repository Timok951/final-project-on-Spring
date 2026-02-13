package com.example.databasework.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // АДМИН
    @GetMapping("/admin/dashboard")   public String adminDashboard()   { return "admin/dashboard"; }
    @GetMapping("/admin/users")       public String adminUsers()       { return "admin/users"; }
    @GetMapping("/admin/groups")      public String adminGroups()      { return "admin/groups"; }
    @GetMapping("/admin/courses")     public String adminCourses()     { return "admin/courses"; }
    @GetMapping("/admin/departments") public String adminDepartments() { return "admin/departments"; }
    @GetMapping("/admin/roles")       public String adminRoles()       { return "admin/roles"; }
    @GetMapping("/admin/profiles")    public String adminProfiles()    { return "admin/profiles"; }
    @GetMapping("/admin/submissions") public String adminSubmissions() { return "admin/submissions"; }
    @GetMapping("/admin/homeworks")   public String adminHomeworks()   { return "admin/homeworks"; }

    // УЧИТЕЛЬ
    @GetMapping("/teacher/students")  public String teacherStudents()  { return "teacher/students"; }
    @GetMapping("/teacher/homeworks") public String teacherHomeworks() { return "teacher/homeworks"; }
    @GetMapping("/teacher/submissions") public String teacherSubmissions() { return "teacher/submissions"; }


    // СТУДЕНТ
    @GetMapping("/student/my-homework") public String studentHomeworks() { return "student/my-homework"; }


    // АВТОРИЗАЦИЯ
    @GetMapping("/login")             public String login()            { return "auth/login"; }
    @GetMapping("/register")          public String register()         { return "auth/register"; }
    @GetMapping("/")                  public String home()             { return "redirect:/login"; }
}
