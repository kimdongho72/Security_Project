<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<style>
    /* 관리자 폼 공통 스타일 */
    .admin-container { 
        max-width: 800px; 
        margin: 50px auto; 
        padding: 30px; 
        border: 1px solid #ddd; 
        border-radius: 10px;
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
    }
    .admin-title { 
        text-align: center; 
        color: #c0392b; 
        margin-bottom: 25px;
    }
    .form-group { 
        margin-bottom: 20px; 
    }
    .form-group label { 
        display: block; 
        margin-bottom: 8px; 
        font-weight: bold; 
        color: #333;
    }
    .form-group input[type="text"], 
    .form-group textarea {
        width: 100%;
        padding: 10px;
        border: 1px solid #ccc;
        border-radius: 4px;
        box-sizing: border-box;
    }
    .form-group textarea {
        min-height: 100px;
        resize: vertical;
    }
    .submit-button {
        padding: 10px 20px;
        background-color: #c0392b;
        color: white;
        border: none;
        border-radius: 4px;
        font-size: 1em;
        cursor: pointer;
        transition: background-color 0.3s;
    }
    .submit-button:hover {
        background-color: #a53023;
    }
</style>

<div class="admin-container">
    <c:if test="${not empty msg}">
        <p style="color: red; font-weight: bold; text-align: center; margin-bottom: 15px;">
            ${msg}
        </p>
    </c:if>

    <h1 class="admin-title"><i class="fas fa-plus-circle"></i> 솔루션 신규 등록</h1>
    
    <form action="${pageContext.request.contextPath}/admin/solutionRegister.do" method="post">
        
        <div class="form-group">
            <label for="title">솔루션 제목 *</label>
            <input type="text" id="title" name="title" required>
        </div>
        
        <div class="form-group">
            <label for="version">버전 *</label>
            <input type="text" id="version" name="version" required placeholder="예: V1.0.0">
        </div>
        
        <div class="form-group">
            <label for="description">솔루션 상세 설명</label>
            <textarea id="description" name="description" placeholder="솔루션의 특징, 기능, 설치 요구사항 등을 자세히 기재하세요."></textarea>
        </div>
        
        <div class="form-group">
            <label for="fileName">솔루션 파일 상태 또는 이름 *</label>
            <input type="text" id="fileName" name="fileName" required 
                   value="파일 미제공" 
                   placeholder="DB 등록을 위해 '파일 미제공' 또는 실제 파일 이름을 입력하세요.">
        </div>
        
        <div style="text-align: right;">
            <button type="submit" class="submit-button">솔루션 등록</button>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />