<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Title</title>
</head>
<body>
    <table>
        <c:forEach items="${users}" var="user">
            <tr>
<%--                <td>${user.id}</td>--%>
                <td>${user}</td>
<%--                <td>${user.email}</td>--%>
<%--                <td>${user.is_active}</td>--%>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
