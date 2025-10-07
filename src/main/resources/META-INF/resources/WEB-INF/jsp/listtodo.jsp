<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
	<head>
		<link href="webjars/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet"></link>
		<title>List Todos Page of ${name}</title>
	</head>
	<body>
		<div class="container">
			<h1>Your todos</h1>
			<table class="table">
				<thead>
					<tr>
						<th>id</th>
						<th>username</th>
						<th>Description</th>
						<th>Target date</th>
						<th>Is Done?</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach items="${todos}" var="todo">
						<tr>
							<td>${todo.id}</td>
							<td>${todo.username}</td>
							<td>${todo.description}</td>
							<td>${todo.targetdate}</td>
							<td>${todo.done}</td>
							<td><a href="delete-todo?id=${todo.id}" class="btn btn-warning">DELETE ${todo.id}</a></td>
							<td><a href="update-todo?id=${todo.id}" class="btn btn-success">UPDATE ${todo.id}</a></td>
						</tr>
					</c:forEach>
				</tbody>
			</div>
		</table>
		<a href="add-todo" class="btn btn-success">add todo</a>
		<script src="webjars/bootstrap/5.1.3/js/bootstrap.min.js"></script>
		<script src="webjars/jquery/3.6.0/jquery.min.js"></script>
	</body>
</html>

