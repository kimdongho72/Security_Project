<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%-- ------------------------------------------------------------ --%>
<%-- 1. 상단 메뉴 인클루드 (topMenu.jsp) --%>
<%-- ------------------------------------------------------------ --%>
<jsp:include page="/WEB-INF/views/include/topMenu.jsp" /> 

<%-- ------------------------------------------------------------ --%>
<%-- 2. 게시판 전용 스타일 정의 (CSS) --%>
<%-- ------------------------------------------------------------ --%>
<style>
/* 게시판 공통 폰트 및 섹션 패딩 */
#content {
    font-family: 'Malgun Gothic', 'Arial', sans-serif;
    padding: 50px 0;
}
.container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 15px;
}

/* 1. 게시판 제목 스타일 (S1 스타일) */
.content-title {
    font-size: 2.2em;
    font-weight: 800;
    color: #003366; /* 진한 남색 */
    margin-bottom: 30px;
    border-bottom: 3px solid #007FFF; /* 포인트 파란색 밑줄 */
    padding-bottom: 10px;
}

/* 🚨 폼 레이아웃 및 너비 문제 해결 CSS 🚨 */
.write-form-container { 
    max-width: 800px; /* ★ 폼의 최대 너비를 800px로 제한 ★ */
    margin: 30px auto; /* 중앙 정렬 및 위아래 여백 */
    padding: 30px; 
    background-color: #FFFFFF;
    border: 1px solid #E0E0E0; 
    border-radius: 8px;
    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.05);
}

/* 폼 그룹 레이아웃 */
.form-group {
    margin-bottom: 20px;
}

/* 제목, 작성자, 내용 필드의 너비를 컨테이너에 맞게 100%로 설정 */
.form-group label {
    display: block; /* 레이블을 블록 요소로 만들어 위로 올림 */
    font-weight: 600;
    margin-bottom: 5px;
    color: #333;
}

.form-group input[type="text"],
.form-group textarea {
    width: 100%; /* 부모 컨테이너(800px)의 100%를 따름 */
    padding: 10px;
    border: 1px solid #CCC;
    border-radius: 4px;
    font-size: 1em;
    box-sizing: border-box; /* 패딩이 너비를 초과하지 않도록 설정 */
}

/* 버튼 영역 */
.form-buttons {
    text-align: right;
    margin-top: 30px;
}

.submit-button, .cancel-button {
    padding: 10px 20px;
    border: none;
    border-radius: 5px;
    font-weight: 600;
    cursor: pointer;
    text-decoration: none; /* 취소 버튼 a 태그 스타일 */
    transition: background-color 0.2s;
}

.submit-button {
    background-color: #0057A0; 
    color: white;
}
.submit-button:hover {
    background-color: #003366;
}

.cancel-button {
    background-color: #6c757d; 
    color: white;
    margin-left: 10px;
}
.cancel-button:hover {
    background-color: #5a6268;
}

</style>

<%-- ------------------------------------------------------------ --%>
<%-- 3. 게시판 작성 본문 섹션 (HTML/JSTL) --%>
<%-- ------------------------------------------------------------ --%>
<section id="content">
    <div class="container">
        
        <h3 class="content-title">게시물 작성</h3>
        
        <div class="write-form-container"> 
            
            <form action="<c:url value='/board/write.do' />" method="post">
                
                <%-- 1. 제목 --%>
                <div class="form-group">
                    <label for="title">제목 *</label>
                    <input type="text" id="title" name="title" required>
                </div>
                
                <%-- 2. 작성자 (로그인 정보 자동 입력 및 표시) --%>
                <div class="form-group">
                    <label>작성자</label>
                    
                    <%-- 🚨 사용자에게 로그인된 이름(혹은 ID)을 표시 🚨 --%>
                    <p style="font-weight: bold; color: #0057A0; margin-top: 5px;">
                        ${ sessionScope.loginUser.userName } (${ sessionScope.loginUser.userId })
                    </p>
                    
                    <%-- 🚨 실제 DB에 전송할 userId는 Hidden 필드로 전달 🚨 --%>
                    <input type="hidden" name="writerId" value="${ sessionScope.loginUser.userId }">
                </div>
                
                <%-- 3. 내용 --%>
                <div class="form-group">
                    <label for="content">내용 *</label>
                    <textarea id="content" name="content" rows="10" required></textarea>
                </div>
                
                <%-- 4. 버튼 --%>
                <div class="form-buttons">
                    <button type="submit" class="submit-button">등록</button>
                    <a href="<c:url value='/board/list.do' />" class="cancel-button">취소</a>
                </div>
                
            </form>
        </div>
        
    </div>
</section>

<%-- ------------------------------------------------------------ --%>
<%-- 4. 하단 메뉴 인클루드 (footer.jsp) --%>
<%-- ------------------------------------------------------------ --%>
<jsp:include page="/WEB-INF/views/include/footer.jsp" />