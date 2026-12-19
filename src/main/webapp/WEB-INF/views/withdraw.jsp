<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Withdraw</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5" style="max-width:420px">
  <h3>Withdraw</h3>
  <p>Balance: <b>₹ <c:out value="${account.balance}"/></b></p>
  <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
  <c:if test="${not empty success}"><div class="alert alert-success"><c:out value="${success}"/></div></c:if>
  <form method="post" action="${pageContext.request.contextPath}/withdraw">
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <input class="form-control mb-3" type="number" step="0.01" min="0.01" name="amount" placeholder="Amount" required>
    <button class="btn btn-warning w-100">Withdraw</button>
  </form>
  <a class="d-block mt-3" href="${pageContext.request.contextPath}/dashboard">Back to dashboard</a>
</div>
</body>
</html>