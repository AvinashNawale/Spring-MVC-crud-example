
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
<title>login</title>
</head>

<body>



	<form action="/login" method="post">

		<h3 style="color: green;">${message}</h3>
		<br> <br> <label>Username</label> &nbsp; &nbsp; <input
			type="text" name="Username"> <br> <br> <label>Password</label>
		&nbsp; &nbsp; <input type="text" name="Password"> <br> <br>
		<input type="submit" value="login"> <a href="/register-user">Click
			here to Register</a>

	</form>

</body>


</html>