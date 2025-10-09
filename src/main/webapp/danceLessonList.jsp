<%@ page import="java.util.List" %>
<%@ page import="com.example.demo.models.DanceLesson" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>All Dance Lessons</title>
</head>
<body>
<h1><%= "The Dance Lessons page:" %></h1>
<table>
    <thead>
        <tr>
           <th>ID</th>
           <th>Style</th>
           <th>Level</th>
           <th>Schedule</th>
           <th>Teacher ID</th>
        </tr>
    </thead>
    <tbody>
    <%
        List<DanceLesson> lessonsList = (List<DanceLesson>)request.getAttribute("danceLessonList");
        for (DanceLesson danceLesson : lessonsList) {
    %>
    <tr>
        <td><%= danceLesson.getId() %></td>
        <td><%= danceLesson.getName() %></td>
        <td><%= danceLesson.getLevel() %></td>
        <td><%= danceLesson.getSchedule() %></td>
        <td><%= danceLesson.getTeacherId() %></td>
    </tr>
    <%
        }
    %>
    </tbody>
</table>

<form action="lessons" method="post">
    <label for="style">Style:</label>
    <input type="text" id="style" name="style" required><br><br>

    <label for="level">Level:</label>
    <input type="text" id="level" name="level" required><br><br>

    <label for="schedule">Schedule:</label>
    <input type="text" id="schedule" name="schedule" required><br><br>

    <label for="teacherId">Teacher ID:</label>
    <input type="number" id="teacherId" name="teacherId" required><br><br>

    <input type="submit" value="Add Dance Lesson">
</form>
</body>
</html>