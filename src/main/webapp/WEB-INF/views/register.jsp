<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Register</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5" style="max-width:420px">
  <h3 class="mb-3">Create Account</h3>
  <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
  <form method="post" action="${pageContext.request.contextPath}/register">
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <input class="form-control mb-2" type="text" name="name" placeholder="Full name" required>
    <input class="form-control mb-2" type="email" name="email" placeholder="Email" required>
    <input class="form-control mb-3" type="password" name="password" placeholder="Password (min 6 chars)" required>
    <button class="btn btn-success w-100">Register</button>
  </form>
  <p class="mt-3">Already registered? <a href="${pageContext.request.contextPath}/login">Login</a></p>
</div>
</body>
</html>