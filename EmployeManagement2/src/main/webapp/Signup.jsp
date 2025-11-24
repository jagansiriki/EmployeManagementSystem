<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignUp</title>
</head>
<body>
<h1>Signup</h1>
<form action="signup" method="post">
<label for="email">Email:</label>
<input type="email" name="email" placeholder="Enter email"><br><br>
<label for="password">Password:</label>
<input type="text" name="password" placeholder="Enter Password"><br><br>
<label for="confirm-password">Confirm-Password:</label>
<input type="password" name="confirm-password" placeholder="Enter a password again"><br>

<input type="submit" value="signup">
<p>Are you a Existing User ?<a href="Index.html">Login</a></p>



</form>

</body>
</html>