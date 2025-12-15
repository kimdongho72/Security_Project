<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<style>
    /* 🚨 솔루션 목록 스타일 🚨 */
    .solution-page-title {
        text-align: center;
        margin-top: 30px;
        margin-bottom: 40px;
        color: #2c3e50;
    }
    
    .solution-container {
        display: flex; /* Flexbox로 가로 정렬 */
        flex-wrap: wrap; 
        gap: 20px; /* 카드 사이 간격 */
        justify-content: center; /* 중앙 정렬 */
        padding: 20px;
        max-width: 1200px; /* 최대 너비 설정 */
        margin: 0 auto;
    }

    .solution-card {
        /* 5개가 한 줄에 들어가도록 너비 설정: (100% / 5) - gap = 약 18% */
        width: 18%; 
        min-width: 200px; /* 작은 화면에서 최소 너비 유지 */
        
        background-color: #ffffff;
        border: 1px solid #e0e0e0;
        border-radius: 10px;
        box-shadow: 0 6px 15px rgba(0, 0, 0, 0.1);
        text-align: center;
        padding: 20px 15px;
        text-decoration: none;
        color: #333;
        transition: transform 0.3s, box-shadow 0.3s, border-color 0.3s;
        display: flex;
        flex-direction: column;
        justify-content: space-between;
        cursor: pointer;
    }

    .solution-card:hover {
        transform: translateY(-8px); /* 마우스 오버 시 위로 살짝 뜸 */
        box-shadow: 0 12px 25px rgba(0, 0, 0, 0.2);
        border-color: #3498db; /* 강조 색상 */
    }

    .card-header i {
        font-size: 3.5em;
        color: #3498db; 
        margin-bottom: 15px;
    }

    .card-body h3 {
        margin: 5px 0 10px 0;
        font-size: 1.3em;
        font-weight: 600;
        line-height: 1.4;
    }

    .card-body .version {
        font-size: 1.0em;
        color: #e74c3c; /* 버전은 눈에 띄게 */
        font-weight: bold;
    }

    .card-body .date {
        font-size: 0.85em;
        color: #95a5a6;
        margin-top: 5px;
    }
    
    .card-footer {
        margin-top: 20px;
        font-size: 0.9em;
        color: #2980b9;
        font-weight: 500;
    }
    
    .no-data {
        text-align: center;
        padding: 50px;
        color: #7f8c8d;
        font-size: 1.2em;
    }
</style>

<div class="main-content">
    <h1 class="solution-page-title">
        <i class="fas fa-cubes"></i> 솔루션 다운로드 센터
    </h1>
    
    <div class="solution-container">
        <c:forEach var="solution" items="${solutionList}" varStatus="status">
            <a href="${pageContext.request.contextPath}/solution/detail.do?solutionNo=${solution.solutionNo}" class="solution-card">
                <div class="card-header">
                    <i class="fas fa-shield-alt"></i> 
                </div>
                <div class="card-body">
                    <h3>${solution.title}</h3>
                    <p class="version">V. ${solution.version}</p>
                    <p class="date">등록일: ${solution.regDate}</p>
                </div>
                <div class="card-footer">
                    <span>상세 보기 &rarr;</span>
                </div>
            </a>
        </c:forEach>
        
        <c:if test="${fn:length(solutionList) == 0}">
             <p class="no-data">현재 등록된 솔루션이 없습니다. (관리자 등록 필요)</p>
        </c:if>
    </div>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />