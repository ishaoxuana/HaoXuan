<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>
<head>
    <title>预约审批管理(管理员端)</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        table { width: 90%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }
        th { background-color: #343a40; color: white; } /* 管理员端使用深色表头加以区分 */
        .nav { margin-bottom: 20px; background: #f8f9fa; padding: 10px; border-radius: 5px; }

        /* 状态颜色样式 */
        .status-0 { color: #ffc107; font-weight: bold; }
        .status-1 { color: #28a745; font-weight: bold; }
        .status-2 { color: #dc3545; font-weight: bold; }

        /* 按钮样式 */
        .btn-pass { background: #28a745; color: white; text-decoration: none; padding: 4px 8px; border-radius: 3px; font-size: 14px;}
        .btn-reject { background: #dc3545; color: white; text-decoration: none; padding: 4px 8px; border-radius: 3px; font-size: 14px; margin-left: 5px;}
    </style>
</head>
<body>
<div class="nav">
    <!-- 【任务14】：使用 EL 表达式获取管理员名字 -->
    管理员：<b> ${user.name} </b> ，您好！
    | <a href="Logout">退出系统</a>
</div>

<h2>全校教室预约审批</h2>
<table>
    <tr>
        <th>申请人</th>
        <th>教室名称</th>
        <th>预约日期</th>
        <th>时间段</th>
        <th>当前状态</th>
        <th>操作审批</th>
    </tr>

    <!-- 【任务15】：使用 c:forEach 遍历 request 域中的 allResList (所有人的预约集合) -->
    <c:forEach items="${resList}" var="res">
        <tr>
            <!-- 【任务16】：使用 EL 表达式输出三表关联查询出的详细信息 -->
            <td> ${res.name} </td>
            <td> ${res.room_name} </td>
            <td> ${res.res_date} </td>
            <td> ${res.time_slot} </td>
            <!-- 【任务17】：根据 res_status 的值显示不同操作 -->
            <td>
                <c:choose>
                    <c:when test="${res.res_status==0}"><span class="status-0">待审批</span></c:when>
                    <c:when test="${res.res_status==1}"><span class="status-1">已通过</span></c:when>
                    <c:otherwise><span class="status-2">已拒绝</span></c:otherwise>
                </c:choose>
            </td>

            <!-- 操作列 -->
            <td>
                <!-- 【任务18】：核心逻辑！使用 c:if 判断，只有当 res_status 为 0 (待审批) 时，才显示"通过"和"拒绝"按钮 -->
                <c:if test="${res.res_status==0}">

                    <!-- 【任务19】：在 href 中拼接 URL 参数，传递要操作的记录ID (resId) 和 目标状态值 (status) 给 Servlet -->
                    <!-- 提示：传给后台 status=1 表示通过 -->
                    <a href="solveAppointment?resId=${res.id}&status=1" class="btn-pass" onclick="return confirm('确定通过该申请吗？')">通过</a>

                    <!-- 提示：传给后台 status=2 表示拒绝 -->
                    <a href="solveAppointment?resId=${res.id}&status=2" class="btn-reject" onclick="return confirm('确定拒绝该申请吗？')">拒绝</a>

                </c:if>

                <!-- 【任务20】：使用 c:if 判断，如果状态不等于0 (即已经审批过了)，则显示 "已处理" 文本 -->
                <c:if test="判断状态是否不等于0">
                    <span style="color: #999;">已处理</span>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>