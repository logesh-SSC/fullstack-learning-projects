<%@page language="java" %>

<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>
        <h1>Welcome to the Result Page For Animal</h1>   
        <!--<h2>Result: <%= session.getAttribute("result") %></h2>   -->
        <h2>Result: ${animal}</h2>    
        <h2>Result: ${pet}</h2>    
    </body>
</html>