<%@page language="java" %>

<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>
        <h1>Welcome to the Index Page</h1>
        <p>This is a simple JSP page.</p>

        <form action="add">
            <label for="num1">Enter first number:</label>
            <input type="text" id="num1" name="num1"><br><br>
            <label for="num2">Enter second number:</label>
            <input type="text" id="num2" name="num2"><br><br>
            <input type="submit" value="Add">
        </form>

        <form action="addAnimal">
            <label for="name">Enter animal name:</label>
            <input type="text" id="name" name="name"><br><br>
            <label for="species">Enter animal species:</label>
            <input type="text" id="species" name="species"><br><br>
            <input type="submit" value="Add Animal">
        </form>
    </body>
</html>