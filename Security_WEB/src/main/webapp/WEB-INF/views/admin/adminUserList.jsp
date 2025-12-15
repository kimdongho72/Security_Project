<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<style>
    /* 관리자 페이지 스타일 */
    .admin-container { max-width: 1000px; margin: 50px auto; padding: 20px; }
    .admin-title { text-align: center; margin-bottom: 30px; color: #c0392b; }
    .user-table { width: 100%; border-collapse: collapse; margin-top: 20px; }
    .user-table th, .user-table td { border: 1px solid #ddd; padding: 12px; text-align: left; }
    .user-table th { background-color: #f2f2f2; color: #333; font-weight: 600; }
    .user-table tr:hover { background-color: #f9f9f9; }
    /* 새로 추가할 버튼 스타일 */
    .admin-button {
        padding: 10px 15px;
        background-color: #27ae60; /* 녹색 계열 */
        color: white;
        text-decoration: none;
        border-radius: 4px;
        font-weight: bold;
        display: inline-block;
        transition: background-color 0.3s;
    }
    .admin-button:hover {
        background-color: #1e8449;
    }
</style>

<div class="admin-container">
    <h1 class="admin-title"><i class="fas fa-users-cog"></i> 관리자 페이지 - 회원 목록</h1>
    
    <div style="margin-bottom: 20px; text-align: right;">
        <a href="${pageContext.request.contextPath}/admin/solutionForm.do" 
           class="admin-button">
            <i class="fas fa-plus-square"></i> 솔루션 등록 페이지로 이동
        </a>
    </div>
    <table class="user-table">
        <thead>
            <tr>
                <th>No.</th>
                <th>아이디</th>
                <th>이름</th>
                <th>이메일</th>
                <th>권한</th>
                <th>가입일</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${not empty userList}">
                    <c:forEach var="user" items="${userList}" varStatus="status">
                        <tr>
                            <td>${status.count}</td>
                            <td>${user.userId}</td>
                            <td>${user.userName}</td>
                            <td>${user.email}</td>
                            <td><span style="font-weight: bold; color: ${user.authority eq 'ADMIN' ? '#c0392b' : '#2980b9'};">${user.authority}</span></td>
                            <td><fmt:formatDate value="${user.regDate}" pattern="yyyy.MM.dd"/></td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr>
                        <td colspan="6" style="text-align: center;">등록된 회원이 없습니다.</td>
                    </tr>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
    
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />