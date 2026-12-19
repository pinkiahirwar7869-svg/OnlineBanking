<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>History</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
  <h3>Transaction History</h3>
  <p>Account: <b><c:out value="${account.accountNumber}"/></b> | Balance: <b>₹ <c:out value="${account.balance}"/></b></p>
  <table class="table table-striped bg-white">
    <thead><tr><th>ID</th><th>Type</th><th>Amount (₹)</th><th>Related Account</th><th>Date/Time</th></tr></thead>
    <tbody>
    <c:forEach var="t" items="${txns}">
      <tr>
        <td><c:out value="${t.txnId}"/></td>
        <td><c:out value="${t.type}"/></td>
        <td><c:out value="${t.amount}"/></td>
        <td><c:out value="${t.relatedAccount}"/></td>
        <td><c:out value="${t.txnTime}"/></td>
      </tr>
    </c:forEach>
    <c:if test="${empty txns}"><tr><td colspan="5" class="text-center">No transactions yet.</td></tr></c:if>
    </tbody>
  </table>
  <a href="${pageContext.request.contextPath}/dashboard">Back to dashboard</a>
</div>
</body>
</html>