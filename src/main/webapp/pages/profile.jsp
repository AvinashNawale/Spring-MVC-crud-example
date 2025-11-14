
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
<title></title>
</head>

<body>



	<form action="/update-user" method="post">

		<h1>Update Profile</h1>


		<label>User ID </label> &nbsp; &nbsp; <input type="hidden" name="id"
			value="${user.id}" readonly>> <br> <br> <label>Username</label>
		&nbsp; &nbsp; <input type="text" name="username"
			value="${user.username}"> <br> <br> <label>Password</label>
		&nbsp; &nbsp; <input type="text" name="password"
			value="${user.password}"> <br>
		<br> <label>DOB</label> &nbsp; &nbsp; <input type="date"
			name="dob" value="${user.dob}"> <br> <br> <label>Gender:</label>
		<br> <input type="radio" name="gender" value="Male"
			<c:if test="${user.gender == 'Male'}">checked</c:if>> Male <br>



		<input type="radio" name="gender" value="Female"
			<c:if test="${user.gender == 'Female'}">checked</c:if>>
		Female <br> <br> <br> <input type="submit"
			value="Update">




	</form>

</body>


</html>