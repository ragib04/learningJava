<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Fruit Application</title>
</head>
<body>

<h2>Fruit Application</h2>

<form action="${pageContext.request.contextPath}/fruits" method="post">
    <label for="fruitName">Fruit:</label>
    <input id="fruitName" type="text" name="fruitName" required>
    <br><br>

    <label for="taste">Taste:</label>
    <input id="taste" type="text" name="taste" required>
    <br><br>

    <button type="submit">Submit</button>
</form>

<p>${message}</p>

</body>
</html>