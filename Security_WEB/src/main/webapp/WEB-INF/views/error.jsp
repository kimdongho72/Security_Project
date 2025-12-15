<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>오류 발생</title>
</head>
<body>
    <div style="text-align: center; margin-top: 100px;">
        <h1 style="color: red;">🚨 요청 처리 중 오류 발생</h1>
        <p>요청 처리 중 문제가 발생했습니다.</p>
        
        <%-- Controller에서 setAttribute로 넘겨준 메시지를 출력 --%>
        <c:if test="${ not empty requestScope.msg }"> 
            <p style="font-weight: bold; color: darkred;">[오류 메시지]: ${ requestScope.msg }</p>
        </c:if>
        
        <a href="${ pageContext.request.contextPath }/board/list.do" style="font-size: 1.2em; text-decoration: none;">[게시판 목록으로 돌아가기]</a>
    </div>
</body>
</html>