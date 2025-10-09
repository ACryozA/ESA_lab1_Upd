package com.example.demo.servlets;

import com.example.demo.models.DanceLesson;
import com.example.demo.service.DanceLessonService;
import com.example.demo.servlets.HelloServlet;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/lessons")
public class DanceLessonServlet extends HelloServlet{
    @EJB
    
     private DanceLessonService lessonService;
@Override
     public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        List<DanceLesson> lessons = lessonService.getAll();
        request.setAttribute("danceLessonList", lessons);
        try {
            getServletContext().getRequestDispatcher("/danceLessonList.jsp").forward(request, response);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }
@Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String style = request.getParameter("style");
        String level = request.getParameter("level");
        String schedule = request.getParameter("schedule");
        int teacher_id = Integer.parseInt(request.getParameter("teacher_id"));

        DanceLesson newLesson = new DanceLesson();
        newLesson.setStyle(style);
        newLesson.setLevel(level);
        newLesson.setSchedule(schedule);
        newLesson.setTeacher_id(teacher_id);
        lessonService.save(newLesson);
        doGet(request, response);
    }

}
