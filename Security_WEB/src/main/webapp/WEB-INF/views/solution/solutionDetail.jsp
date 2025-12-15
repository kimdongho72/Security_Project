<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<%-- 🚨 헤더/푸터 인클루드 코드는 네 프로젝트 경로에 맞게 넣어줘 🚨 --%>
<%-- 예: <jsp:include page="../common/header.jsp" /> --%>

<style>
    /* 🚨 상세 페이지 스타일 🚨 */
    .detail-container {
        max-width: 900px;
        margin: 50px auto;
        padding: 30px;
        background-color: #ffffff;
        border-radius: 12px;
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
    }

    .detail-header {
        display: flex;
        align-items: center;
        border-bottom: 2px solid #3498db;
        padding-bottom: 15px;
        margin-bottom: 25px;
    }

    .detail-icon {
        font-size: 3em;
        color: #3498db;
        margin-right: 20px;
    }

    .detail-title h1 {
        margin: 0;
        font-size: 2.2em;
        color: #2c3e50;
    }

    .detail-title p {
        margin: 5px 0 0;
        color: #7f8c8d;
        font-size: 1em;
    }

    .detail-info {
        display: flex;
        justify-content: space-between;
        margin-bottom: 30px;
        padding: 15px 0;
        border-top: 1px solid #eee;
        border-bottom: 1px solid #eee;
    }

    .info-item {
        flex: 1;
        text-align: center;
        font-size: 1em;
        color: #2c3e50;
    }
    
    .info-item span {
        display: block;
        font-weight: bold;
        color: #34495e;
        margin-top: 5px;
    }

    .detail-description h2 {
        color: #34495e;
        border-left: 5px solid #3498db;
        padding-left: 10px;
        margin-bottom: 15px;
        font-size: 1.5em;
    }

    .detail-description pre {
        white-space: pre-wrap;
        word-wrap: break-word;
        background-color: #f9f9f9;
        padding: 15px;
        border-radius: 8px;
        line-height: 1.6;
        color: #333;
        border: 1px solid #f1f1f1;
    }

    .action-area {
        text-align: right;
        margin-top: 30px;
    }

    .btn-download {
        background-color: #2ecc71;
        color: white;
        padding: 12px 25px;
        border: none;
        border-radius: 5px;
        font-size: 1.1em;
        cursor: pointer;
        transition: background-color 0.3s;
        text-decoration: none; 
        font-weight: bold;
    }

    .btn-download:hover {
        background-color: #27ae60;
    }
    
    .btn-list {
        background-color: #95a5a6;
        color: white;
        padding: 12px 25px;
        border-radius: 5px;
        font-size: 1.1em;
        cursor: pointer;
        transition: background-color 0.3s;
        text-decoration: none;
        margin-right: 10px;
    }
    .btn-list:hover {
        background-color: #7f8c8d;
    }

</style>

<c:if test="${solution != null}">
    <div class="detail-container">
        
        <div class="detail-header">
            <i class="fas fa-microchip detail-icon"></i>
            <div class="detail-title">
                <h1>${solution.title}</h1>
                <p>등록 번호: ${solution.solutionNo} | 등록자: ${solution.userId}</p>
            </div>
        </div>

        <div class="detail-info">
            <div class="info-item">
                버전
                <span>${solution.version}</span>
            </div>
            <div class="info-item">
                등록 파일
                <span>${solution.fileName}</span>
            </div>
            <div class="info-item">
                등록일
                <span>${solution.regDate}</span>
            </div>
        </div>

        <div class="detail-description">
            <h2>솔루션 상세 설명</h2>
            <pre>${solution.description}</pre>
        </div>

        <div class="action-area">
            <a href="${pageContext.request.contextPath}/solution/list.do" class="btn-list">
                <i class="fas fa-list"></i> 목록으로
            </a>
            
            <a href="${pageContext.request.contextPath}/solution/download.do?solutionNo=${solutionVO.solutionNo}&solutionTitle=${solutionVO.title}" class="btn-download">
    솔루션 다운로드
</a>
        </div>
        
    </div>
</c:if>

<c:if test="${solution == null}">
    <div class="detail-container" style="text-align: center;">
        <h1 style="color: #e74c3c;">🚨 오류 🚨</h1>
        <p>요청하신 솔루션 정보를 찾을 수 없거나 데이터가 누락되었습니다.</p>
        <a href="${pageContext.request.contextPath}/solution/list.do" class="btn-list">목록으로 돌아가기</a>
    </div>
</c:if>

<%-- 예: <jsp:include page="../common/footer.jsp" /> --%>