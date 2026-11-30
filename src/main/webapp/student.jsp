<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
</head>
<body>

<h2>Student Registration Form</h2>

<form action="${pageContext.request.contextPath}/students"
      method="post">

    <label>Student Name:</label>
    <input type="text" name="studentName" required>
    <br><br>

    <label>Course:</label>
    <input type="text" name="course" required>
    <br><br>

    <label>Email:</label>
    <input type="email" name="email" required>
    <br><br>

    <label>Throughouts:</label>
    <input type="text" name="throughouts" required>
    <br><br>

    <label>Qualification:</label>
    <input type="text" name="qualification" required>
    <br><br>

    <button type="submit">Submit</button>
</form>

<%
    String message = (String) request.getAttribute("message");

    if (message != null) {
%>
        <h3><%= message %></h3>
<%
    }
%>

</body>
</html>