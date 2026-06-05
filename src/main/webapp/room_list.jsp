<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>
<head>
    <title>可用教室列表</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        table { width: 80%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }
        th { background-color: #007bff; color: white; }
        .nav { margin-bottom: 20px; }
        .btn-book { background: #28a745; color: white; text-decoration: none; padding: 5px 10px; border-radius: 3px; }
    </style>
</head>
<body>
<div class="nav">
    <!-- 【任务3】：使用 EL 表达式从 Session 中获取当前登录人的名字 -->
    欢迎您：<b> ${user.name} </b>
    | <a href="login.jsp">退出登录</a>
    | <a href="myReservations">我的预约</a>
</div>

<h2>可用教室列表</h2>
<table>
    <tr>
        <th>教室名称</th>
        <th>容纳人数</th>
        <th>投影仪</th>
        <th>操作</th>
    </tr>

    <!-- 【任务4】：使用 c:forEach 遍历 request 域中的 roomList -->
    <c:forEach items="${roomList}" var="room">
        <tr>
            <td> ${room.room_name} </td>
            <td> ${room.capacity} 人</td>
            <td>
                <!-- 【任务5】：使用 c:if 判断，如果 has_projector 为 1 显示"有"，为 0 显示"无" -->
                <c:if test="${room.has_projector==1}"> 有 </c:if>
                <c:if test="${room.has_projector==0}"> 无 </c:if>
            </td>
            <td>
                <!-- 【任务6】：将教室的 ID 作为参数拼接到 URL 后面，传递给预约页面 -->
                <a href="book_room.jsp?roomId=${room.id}" class="btn-book">立即预约</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>