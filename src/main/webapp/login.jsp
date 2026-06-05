<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>教室预约系统 - 登录</title>
    <style>
        body { font-family: Arial; background-color: #f4f5f7; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .login-box { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); width: 300px; text-align: center; }
        .login-box input { width: 90%; padding: 10px; margin: 10px 0; border: 1px solid #ccc; border-radius: 4px; }
        .btn { background: #007bff; color: white; border: none; padding: 10px 20px; border-radius: 4px; cursor: pointer; width: 100%; }
        .error { color: red; font-size: 14px; }
    </style>
</head>
<body>
<div class="login-box">
    <h2>系统登录</h2>
    <!-- 【任务1】：配置表单提交到 Servlet.LoginServlet 的路径，并设置提交方式为 post -->
    <form action="Login" method="post">
        <input type="text" name="username" placeholder="请输入用户名" required>
        <input type="password" name="password" placeholder="请输入密码" required>

        <!-- 【任务2】：使用 EL 表达式接收并显示 request 域中的错误提示信息 (如密码错误) -->
        <c:if test="${error == 1}">
            <p class="error">密码错误！！！</p>
        </c:if>
        <c:if test="${nologin == 1}">
            <p class="error">您尚未登入!!!</p>
        </c:if>
        <c:if test="${noadmin == 1}">
            <p class="error">充值648送管理员~</p>
        </c:if>
        <button type="submit" class="btn">登 录</button>
    </form>
</div>

</body>
</html>