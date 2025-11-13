<html>
<head><title>Login</title></head>
<body>
<h2>Login</h2>
<form action="LoginServlet" method="post">
  Username: <input type="text" name="username" required/><br/>
  Password: <input type="password" name="password" required/><br/>
  <input type="submit" value="Login"/>
</form>
<p style="color:red">${requestScope.error}</p>
<p><a href="register.jsp">Register</a></p>
</body>
</html>
