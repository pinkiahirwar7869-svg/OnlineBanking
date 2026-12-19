<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Dashboard</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
  <div class="d-flex justify-content-between">
    <h3>Welcome, <c:out value="${sessionScope.user.fullName}"/></h3>
    <a class="btn btn-outline-danger" href="${pageContext.request.contextPath}/logout">Logout</a>
  </div>
  <div class="card mt-4"><div class="card-body">
    <p class="mb-1">Account Number: <b><c:out value="${account.accountNumber}"/></b></p>
    <h4>Balance: ₹ <c:out value="${account.balance}"/></h4>
  </div></div>
  <div class="mt-4">
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/deposit">Deposit</a>
    <a class="btn btn-warning" href="${pageContext.request.contextPath}/withdraw">Withdraw</a>
    <a class="btn btn-info" href="${pageContext.request.contextPath}/transfer">Transfer</a>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/history">History</a>
  </div>
</div>
</body>
</html>