<%@ page import="java.util.List" %>
<%@ page import="com.example.demo.models.DanceTeacher" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>All Dance Teachers</title>
</head>
<body>
<h1><%= "The Dance Teachers page:" %>
    <table>
        <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Age</th>
                    <th>Phone</th>
                </tr>
        </thead>
        <tbody>
        <%
            List<DanceStudio> danceTeacherList = (List<DanceTeacher>)request.getAttribute("danceTeacherList");
            for (DanceTeacher teacher : danceTeacherList) {
        %>
        <tr>
             <td><%= teacher.getId() %></td>
             <td><%= teacher.getName() %></td>
             <td><%= teacher.getAge() %></td>
             <td><%= teacher.getPhone() %></td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <form action="teachers" method="post">
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" required><br><br>

        <label for="address">Age:</label>
        <input type="text" id="age" name="age" required><br><br>

        <label for="phone">Phone:</label>
        <input type="text" id="phone" name="phone" required><br><br>

        <input type="submit" value="Add Teacher">
    </form>
</body>
</html>