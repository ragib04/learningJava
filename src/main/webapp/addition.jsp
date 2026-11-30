<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Addition</title>
</head>
<body>

<h2>Add Two Numbers</h2>

<form action="${pageContext.request.contextPath}/addition" method="post">
    <label for="firstNumber">First number:</label>
    <input id="firstNumber" type="number" name="firstNumber"
           step="any" required>

    <label for="secondNumber">Second number:</label>
    <input id="secondNumber" type="number" name="secondNumber"
           step="any" required>
    <br><br>

    <button type="submit">submit</button>
</form>

<% if (request.getAttribute("result") != null) { %>
    <h3>Result: ${result}</h3>
<% } %>


</body>
</html>
