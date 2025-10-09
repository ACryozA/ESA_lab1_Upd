package com.example.demo.servlets;

import com.example.demo.models.DanceLesson;
import com.example.demo.models.DanceTeacher;
import com.example.demo.service.DanceLessonService;
import com.example.demo.service.DanceTeacherService;
import com.example.demo.servlets.HelloServlet;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/teachers")
public class DanceTeacherServlet extends HelloServlet{
     @EJB
    private DanceTeacherService teacherService;
    @Override
     public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        List<DanceTeacher> teachers = teacherService.getAll();
        request.setAttribute("danceTeacherList", teachers);
        try {
            getServletContext().getRequestDispatcher("/danceTeacherList.jsp").forward(request, response);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }
        @Override
     public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String phone = request.getParameter("phone");
        int id = Integer.parseInt(request.getParameter("id"));

        DanceTeacher newTeacher = new DanceTeacher();
        newTeacher.setName(name);
        newTeacher.setAge(age);
        newTeacher.setPhone(phone);
        newTeacher.setId(id);
        teacherService.save(newTeacher);
        doGet(request, response);
    }
}
