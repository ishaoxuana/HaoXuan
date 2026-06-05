<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>
<head>
    <title>我的预约记录</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        table { width: 80%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }
        th { background-color: #17a2b8; color: white; }
        .nav { margin-bottom: 20px; }
        /* 状态颜色样式 */
        .status-0 { color: #ffc107; font-weight: bold; } /* 待审批: 黄色 */
        .status-1 { color: #28a745; font-weight: bold; } /* 已通过: 绿色 */
        .status-2 { color: #dc3545; font-weight: bold; } /* 已拒绝: 红色 */
    </style>
</head>
<body>
<div class="nav">
    <!-- 【任务9】：使用 EL 表达式从 Session 中获取当前登录人的名字 -->
    <b> ${user.name} </b> 的预约历史
    | <a href="Room">返回列表</a>
</div>

<h2>我的预约记录</h2>
<table>
    <tr>
        <th>序号</th>
        <th>教室名称</th>
        <th>预约日期</th>
        <th>时间段</th>
        <th>当前状态</th>
    </tr>

    <!-- 【任务10】：使用 c:forEach 遍历 request 域中的 myResList (我的预约集合) -->
    <!-- 要求加上 varStatus 属性用于输出序号 -->
    <c:forEach items="${rvList}" var="res" varStatus="status">
        <tr>
            <!-- 输出循环的序号 -->
            <td> ${status.count} </td>
            <!-- 【任务11】：使用 EL 表达式输出关联查询到的教室名称、预约日期和时间段 -->
            <td> ${res.room_id} </td>
            <td> ${res.res_date} </td>
            <td> ${res.time_slot} </td>

            <td>
                <!-- 【任务12】：使用 JSTL 的 c:choose、c:when 标签，根据 res_status 的值显示不同文字和样式 -->
                <!-- 提示：0-待审批，1-已通过，2-已拒绝 -->
                <c:choose>
                    <c:when test="${res.res_status==0}">
                        <span class="status-0">待审批</span>
                    </c:when>
                    <c:when test="${res.res_status==1}">
                        <span class="status-1">已通过</span>
                    </c:when>
                    <c:otherwise>
                        <span class="status-2">已拒绝</span>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
</table>

<!-- 数据为空时的提示 -->
<!-- 【任务13】：使用 c:if 判断集合是否为空，为空则显示下方 div -->
<c:if test="${empty rvList}">
    <div style="text-align: center; color: #666; margin-top: 20px; width: 80%;">
        您暂时还没有预约记录哦~
    </div>
</c:if>
</body>
</html>