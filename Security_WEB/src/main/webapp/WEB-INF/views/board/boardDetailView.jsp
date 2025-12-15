<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<%-- 게시글 상세 뷰 전용 스타일 정의 (CSS) --%>
<style>
/* 게시판 상세 페이지 공통 폰트 및 섹션 패딩 */
#content {
    font-family: 'Malgun Gothic', 'Arial', sans-serif;
    padding: 50px 0;
}
.container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 15px;
}

/* 1. 페이지 제목 스타일 */
.content-title {
    font-size: 2.2em;
    font-weight: 800;
    color: #003366; /* 진한 남색 */
    margin-bottom: 30px;
    border-bottom: 3px solid #007FFF; /* 포인트 파란색 밑줄 */
    padding-bottom: 10px;
}

/* 2. 게시글 컨테이너 스타일 (카드 대체) */
.post-container {
    border: 1px solid #E0E0E0; /* 연한 테두리 */
    border-radius: 8px;
    background-color: #FFFFFF;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05); /* 은은한 그림자 */
    padding: 30px;
    margin-bottom: 30px;
}

/* 게시글 제목 스타일 */
.post-title {
    font-size: 1.8em;
    font-weight: 700;
    color: #003366;
    margin-bottom: 10px;
    padding-bottom: 10px;
    border-bottom: 1px solid #F0F0F0; /* 제목 아래 얇은 구분선 */
}

/* 정보 메타데이터 스타일 (작성자, 등록일, 조회수) */
.post-meta {
    font-size: 0.95em;
    color: #888888;
    margin-bottom: 25px;
}
.post-meta strong {
    color: #555555;
    font-weight: 500;
}
/* 작성자 강조 스타일 (나중에 링크로 바꿀 예정) */
.post-meta .writer-id {
    color: #0057A0; /* 메인 블루 */
    font-weight: 600;
}

/* 3. 본문 영역 스타일 */
.post-body {
    min-height: 200px; /* 본문 최소 높이 */
    line-height: 1.8; /* 가독성 위한 줄 간격 */
    color: #333333;
    padding-top: 20px;
    border-top: 1px solid #E0E0E0; /* 정보와 본문 사이의 명확한 구분선 */
    white-space: pre-wrap; /* 줄바꿈 유지 */
}

/* 4. 버튼 영역 스타일 */
.action-buttons {
    text-align: right;
}
.action-buttons .btn {
    padding: 10px 20px;
    border-radius: 5px;
    font-weight: 600;
    text-decoration: none;
    transition: background-color 0.2s ease;
}

/* 버튼별 색상 (S1 테마) */
.btn-update {
    background-color: #007FFF; /* 수정: 포인트 블루 */
    color: #FFFFFF;
    border: none;
}
.btn-update:hover { background-color: #0057A0; }

.btn-delete {
    background-color: #CC0000; /* 삭제: 빨간색 */
    color: #FFFFFF;
    border: none;
}
.btn-delete:hover { background-color: #990000; }

.btn-list {
    background-color: #777777; /* 목록: 회색 */
    color: #FFFFFF;
    border: none;
}
.btn-list:hover { background-color: #555555; }
</style>

<section id="content">
    <div class="container">
        
        <h3 class="content-title">게시글 상세 보기</h3>
        
        <div class="post-container">
            
            <%-- 게시글 제목 --%>
            <h1 class="post-title">${ board.title }</h1>
            
            <%-- 메타데이터 (작성자, 등록일, 조회수) --%>
            <div class="post-meta">
                작성자: <span class="writer-id">${ board.writerId }</span> 
                | <strong>등록일:</strong> <fmt:formatDate value="${ board.regDate }" pattern="yyyy-MM-dd HH:mm"/>
                | <strong>조회수:</strong> ${ board.views }
            </div>
            
            <%-- 본문 --%>
            <div class="post-body">
                <p>${ board.content }</p>
            </div>
            
        </div>
        
        <%-- 버튼 영역 --%>
        <div class="mt-4 action-buttons">
            
            <%-- 🚨 수정: 로그인 O, 작성자 O일 때만 수정/삭제 버튼 노출 🚨 --%>
            <c:if test="${ not empty sessionScope.loginUser and sessionScope.loginUser.userId eq board.writerId }">
                <a href="<c:url value='/board/updateForm.do?boardId=${ board.boardId }' />" class="btn btn-update">수정</a>
                
                <a href="<c:url value='/board/delete.do?boardId=${ board.boardId }' />" class="btn btn-delete" onclick="return confirm('정말 삭제하시겠습니까?');">삭제</a>
            </c:if>
            
            <a href="<c:url value='/board/list.do' />" class="btn btn-list">목록으로</a>
        </div>        
        
    </div>
</section>

<%-- ------------------------------------------------------------ --%>
<%-- 5. 메시지 출력 JavaScript (컨트롤러에서 담은 세션 메시지 출력) --%>
<%-- ------------------------------------------------------------ --%>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        
        // 🚨 1. 세션 메시지 출력 로직 🚨
        const sessionMsg = '${ sessionScope.msg }';
        if (sessionMsg && sessionMsg.trim() !== "") {
            alert(sessionMsg);
            // 메시지 제거는 스크립틀릿 영역에서 처리됨.
        }
        
    });
</script>

<%-- 🚨 2. 세션 메시지 즉시 제거 (스크립틀릿 사용) 🚨 --%>
<%-- 메시지가 한 번만 뜨도록, JSP 렌더링 후 서버에서 속성을 바로 삭제함 --%>
<c:if test="${ not empty sessionScope.msg }">
    <% session.removeAttribute("msg"); %>
</c:if>


<jsp:include page="/WEB-INF/views/include/footer.jsp" />