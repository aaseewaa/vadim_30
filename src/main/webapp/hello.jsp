<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
</head>
<body>
    <h1>Приветствие</h1>
    <table>
    <c:forEach items="${users}" var="user" varStatus="status">
        <tr>
            <c:set var="userGroup" value="${groupMap[user.groupId]}" />
            <td>${status.count}</td>
            <td>${user.name}</td>
            <td>${userGroup.name}</td>
        </tr>
    </c:forEach>
    </table>

</body>
</html>
