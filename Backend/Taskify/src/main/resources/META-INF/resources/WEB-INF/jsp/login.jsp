<html>
<head>
<title>My Second JSP Page</title>
</head>
<body>
	<div class="container">
		<h1>Hello this is LOGIN Page!</h1>
		<pre>${errorMessage}</pre>
		<form method="post">
			Name: <input type="text" placeholder="Enter a Name" name="name">
			Password: <input type="password" name="password"> <input
				type="submit">
		</form>
	</div>
</body>
</html>