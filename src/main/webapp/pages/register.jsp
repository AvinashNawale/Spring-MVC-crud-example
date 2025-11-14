     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
<title>Register</title>
</head>

<body>

	<form action="/register-user" method="post">

		<label>Username</label> &nbsp; &nbsp; <input type="text"
			name="username"> <br> <br>
		<label>Password</label> &nbsp; &nbsp; <input type="text"
			name="password"> <br> <label>DOB</label> &nbsp; &nbsp; <input
			type="date" name="dob"> <br> <label>Gender:</label><br>
		<input type="radio" name="gender" value="Male"> Male <br>
		<input type="radio" name="gender" value="Female"> Female <br>
		<br> <br>
		<input type="submit" value="Register"> <a
			href="/register-user ">Click here to Register</a>


	</form>

</body>


</html>