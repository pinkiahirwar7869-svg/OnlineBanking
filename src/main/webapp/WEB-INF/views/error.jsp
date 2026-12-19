<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
  <title>Error</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5 text-center">
  <h3>Something went wrong</h3>
  <p>Please try again later.</p>
  <a href="${pageContext.request.contextPath}/dashboard">Go to dashboard</a>
</div>
</body>
</html>