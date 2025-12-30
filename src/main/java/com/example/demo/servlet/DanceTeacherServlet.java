package com.example.demo.servlet;

import com.example.demo.model.DanceTeacher;
import com.example.demo.service.DanceTeacherService;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "DanceTeacherServlet", urlPatterns = {"/teachers"})
public class DanceTeacherServlet extends HttpServlet {

    @EJB
    private DanceTeacherService teacherService;

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String action = request.getParameter("action");
        String idParam = request.getParameter("id");

        if ("delete".equals(action) && idParam != null && !idParam.isEmpty()) {
            int id = Integer.parseInt(idParam);
            teacherService.delete(id);
            response.sendRedirect("teachers");
            return;
        }

        if ("edit".equals(action) && idParam != null && !idParam.isEmpty()) {
            int id = Integer.parseInt(idParam);
            DanceTeacher teacher = teacherService.getById(id);
            request.setAttribute("editTeacher", teacher);
        }

        List<DanceTeacher> teachers = teacherService.getAll();
        request.setAttribute("danceTeacherList", teachers);
        try {
            getServletContext()
                    .getRequestDispatcher("/danceTeacherList.jsp")
                    .forward(request, response);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String phone = request.getParameter("phone");

        DanceTeacher teacher = new DanceTeacher();
        teacher.setName(name);
        teacher.setAge(age);
        teacher.setPhone(phone);

        if (idParam != null && !idParam.isEmpty()) {
            teacher.setId(Integer.parseInt(idParam));
            teacherService.update(teacher);
        } else {
            teacherService.save(teacher);
        }

        response.sendRedirect("teachers");
    }
}

