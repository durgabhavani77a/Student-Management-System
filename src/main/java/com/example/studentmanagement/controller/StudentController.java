package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    @ResponseBody
    public String viewStudents() {
        List<Student> list = service.getAllStudents();
        StringBuilder html = new StringBuilder();

        html.append("""
            <html>
            <head>
                <link rel='stylesheet' href='/css/style.css'/>
                <title>Student List</title>
            </head>
            <body>
                <h2>Student List</h2>
                <div style='text-align:center; margin-bottom: 15px;'>
                    <a href='/add'>Add Student</a>
                </div>
                <table>
                    <tr><th>ID</th><th>Name</th><th>Email</th><th>Actions</th></tr>
        """);

        for (Student s : list) {
            html.append("<tr>")
                .append("<td>").append(s.getId()).append("</td>")
                .append("<td>").append(s.getName()).append("</td>")
                .append("<td>").append(s.getEmail()).append("</td>")
                .append("<td>")
                .append("<a href='/edit/").append(s.getId()).append("'>Edit</a>")
                .append(" | ")
                .append("<a href='/delete/").append(s.getId()).append("'>Delete</a>")
                .append("</td></tr>");
        }

        html.append("""
                </table>
            </body>
            </html>
        """);

        return html.toString();
    }

    @GetMapping("/add")
    @ResponseBody
    public String addForm() {
        return """
            <html>
            <head><link rel='stylesheet' href='/css/style.css'/></head>
            <body>
                <h2>Add Student</h2>
                <form action='/save' method='post' style='text-align:center;'>
                    Name: <input name='name'/><br/><br/>
                    Email: <input name='email'/><br/><br/>
                    <input type='submit' value='Add Student'/>
                </form>
            </body>
            </html>
        """;
    }

    @PostMapping("/save")
    public RedirectView saveStudent(@ModelAttribute Student student) {
        service.saveStudent(student);
        return new RedirectView("/");
    }

    @GetMapping("/edit/{id}")
    @ResponseBody
    public String editForm(@PathVariable Long id) {
        Student s = service.getStudentById(id);
        return """
            <html>
            <head><link rel='stylesheet' href='/css/style.css'/></head>
            <body>
                <h2>Edit Student</h2>
                <form action='/update/""" + s.getId() + "' method='post' style='text-align:center;'>" +
                "Name: <input name='name' value='" + s.getName() + "'/><br/><br/>" +
                "Email: <input name='email' value='" + s.getEmail() + "'/><br/><br/>" +
                "<input type='submit' value='Update Student'/>" +
                "</form></body></html>";
    }

    @PostMapping("/update/{id}")
    public RedirectView updateStudent(@PathVariable Long id, @ModelAttribute Student student) {
        student.setId(id);
        service.saveStudent(student);
        return new RedirectView("/");
    }

    @GetMapping("/delete/{id}")
    public RedirectView deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return new RedirectView("/");
    }
}
