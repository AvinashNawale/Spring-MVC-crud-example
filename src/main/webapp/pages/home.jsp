     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
<title>Home Page</title>
</head>
<body>

	<c:if test="${message ne null and message ne ''}">

<script>
alert ("${message}");
</script>

	</c:if>


	<h1>Employee</h1>
	<table border="1">
		<thead>
			<tr>

				<th>Id</th>
				<th>DOB</th>
				<th>Gender</th>

				<th>Username</th>
				<th>Password</th>
                <th>Action</th>

			</tr>
		</thead>

		<tbody>
			<c:forEach items= "${users}" var="u">
				<tr>
					<td>${u.id}</td>
					<td>${u.dob}</td>
					<td>${u.gender}</td>
					<td>${u.password}</td>
					<td>${u.username}</td>
          		   <td> 
          		   <a href="/delete-user/${u.id}">Delete</a>
          		   <a href="/show-user/${u.id}">Show</a>
          		   
 					</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>