package com.example.demo.servlet;

import com.example.demo.model.DanceLesson;
import com.example.demo.model.DanceTeacher;
import com.example.demo.service.DanceLessonService;
import com.example.demo.service.DanceTeacherService;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "DanceLessonServlet", urlPatterns = {"/lessons"})
public class DanceLessonServlet extends HttpServlet {

    @EJB
    private DanceLessonService lessonService;
    @EJB
    private DanceTeacherService teacherService;

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String action = request.getParameter("action");
        String idParam = request.getParameter("id");

        if ("delete".equals(action) && idParam != null && !idParam.isEmpty()) {
            int id = Integer.parseInt(idParam);
            lessonService.delete(id);
            response.sendRedirect("lessons");
            return;
        }

        if ("edit".equals(action) && idParam != null && !idParam.isEmpty()) {
            int id = Integer.parseInt(idParam);
            DanceLesson lesson = lessonService.getById(id);
            request.setAttribute("editLesson", lesson);
        }

        List<DanceLesson> lessons = lessonService.getAll();
        List<DanceTeacher> teachers = teacherService.getAll();
        request.setAttribute("danceLessonList", lessons);
        request.setAttribute("teachers", teachers);
        try {
            getServletContext()
                    .getRequestDispatcher("/danceLessonList.jsp")
                    .forward(request, response);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String idParam = request.getParameter("id");
        String style = request.getParameter("style");
        String level = request.getParameter("level");
        String schedule = request.getParameter("schedule");
        int teacherId = Integer.parseInt(request.getParameter("teacherId"));

        DanceLesson lesson = new DanceLesson();
        lesson.setStyle(style);
        lesson.setLevel(level);
        lesson.setSchedule(schedule);
        lesson.setTeacher(teacherService.getById(teacherId));

        if (idParam != null && !idParam.isEmpty()) {
            lesson.setId(Integer.parseInt(idParam));
            lessonService.update(lesson);
        } else {
            lessonService.save(lesson);
        }

        response.sendRedirect("lessons");
    }
}

