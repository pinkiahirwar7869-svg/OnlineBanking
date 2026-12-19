<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Login</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5" style="max-width:420px">
  <h3 class="mb-3">Bank Login</h3>
  <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
  <c:if test="${not empty success}"><div class="alert alert-success"><c:out value="${success}"/></div></c:if>
  <form method="post" action="${pageContext.request.contextPath}/login">
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <input class="form-control mb-2" type="email" name="email" placeholder="Email" required>
    <input class="form-control mb-3" type="password" name="password" placeholder="Password" required>
    <button class="btn btn-primary w-100">Login</button>
  </form>
  <p class="mt-3">New user? <a href="${pageContext.request.contextPath}/register">Register</a></p>
</div>
</body>
</html>