<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>填写预约信息</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        .form-box { border: 1px solid #ccc; padding: 20px; width: 400px; border-radius: 5px; }
        .form-group { margin-bottom: 15px; }
        input[type="date"], select { width: 100%; padding: 8px; }
        .btn { background: #007bff; color: white; border: none; padding: 10px; cursor: pointer; }
    </style>
</head>
<body>
<h2>填写预约申请</h2>
<div class="form-box">
    <!-- 【任务7】：配置提交到处理预约逻辑的 Servlet -->
    <form action="submitAppointment" method="post">

        <!-- 【任务8】：使用 EL 表达式获取 URL 地址栏传过来的 roomId 参数，放入隐藏域中一并提交 -->
        <input type="hidden" name="roomId" value="${param.roomId}">

        <div class="form-group">
            <label>预约日期：</label>
            <input type="date" name="resDate" required>
        </div>
        <div class="form-group">
            <label>选择时间段：</label>
            <select name="timeSlot">
                <option value="09:00-11:00">上午 09:00 - 11:00</option>
                <option value="14:00-16:00">下午 14:00 - 16:00</option>
                <option value="16:00-18:00">下午 16:00 - 18:00</option>
            </select>
        </div>
        <button type="submit" class="btn">提交申请</button>
        <a href="javascript:history.back();" style="margin-left: 10px;">返回</a>
    </form>
</div>
</body>
</html>