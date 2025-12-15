<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<%-- 게시글 수정 폼 전용 스타일 정의 (CSS) --%>
<style>
/* 폼 섹션 공통 폰트 및 패딩 */
#content {
    font-family: 'Malgun Gothic', 'Arial', sans-serif;
    padding: 50px 0;
}
.container {
    max-width: 800px; /* 폼 컨테이너 너비를 줄여서 집중도 높임 */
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

/* 2. 폼 필드 스타일 */
.form-group label {
    font-weight: 600;
    color: #003366; /* 라벨 색상 강조 */
    margin-bottom: 8px;
    display: block; /* label을 블록 요소로 만들어 간격 확보 */
}

/* 입력 필드 (input, textarea) 기본 스타일 */
.form-control-styled {
    display: block;
    width: 100%;
    padding: 12px;
    font-size: 1em;
    line-height: 1.5;
    color: #495057;
    background-color: #fff;
    background-clip: padding-box;
    border: 1px solid #CED4DA;
    border-radius: 4px;
    transition: border-color 0.15s ease-in-out, box-shadow 0.15s ease-in-out;
}

/* 포커스 시 S1 스타일 적용 */
.form-control-styled:focus {
    color: #495057;
    background-color: #fff;
    border-color: #007FFF; /* 포인트 블루 색상 테두리 */
    outline: 0;
    box-shadow: 0 0 0 0.2rem rgba(0, 127, 255, 0.25); /* 연한 포인트 블루 그림자 */
}

/* 읽기 전용 필드 스타일 */
#writerId {
    background-color: #F7F7F7; /* 회색 배경 */
    color: #888888;
    cursor: not-allowed;
}

/* 3. 버튼 스타일 */
.btn-submit {
    background-color: #007FFF; /* 수정 완료: 포인트 블루 */
    color: #FFFFFF;
    padding: 12px 30px;
    font-size: 1.1em;
    font-weight: 700;
    border: none;
    border-radius: 5px;
    transition: background-color 0.2s ease;
}
.btn-submit:hover {
    background-color: #0057A0;
}

.btn-cancel {
    background-color: #777777; /* 취소: 회색 */
    color: #FFFFFF;
    padding: 12px 30px;
    font-size: 1.1em;
    font-weight: 700;
    border: none;
    border-radius: 5px;
    text-decoration: none;
    margin-left: 15px;
    transition: background-color 0.2s ease;
}
.btn-cancel:hover {
    background-color: #555555;
}
</style>

<section id="content">
    <div class="container">
        
        <h3 class="content-title">게시글 수정</h3>
        
        <form action="<c:url value='/board/update.do' />" method="post">
    
            <input type="hidden" name="boardId" value="${ board.boardId }">
          
            <div class="form-group mb-4">
                <label for="title">제목</label>
                <input type="text" class="form-control-styled" id="title" name="title" value="${ board.title }" required>
            </div>
            
            <div class="form-group mb-4">
                <label for="writerId">작성자 ID</label>
                <input type="text" class="form-control-styled" id="writerId" name="writerId" value="${ board.writerId }" readonly>
            </div>
            
            <div class="form-group mb-5">
                <label for="content">내용</label>
                <textarea class="form-control-styled" id="content" name="content" rows="10" required>${ board.content }</textarea>
            </div>
            
            <div class="text-center">
                <button type="submit" class="btn-submit">수정 완료</button>
                <a href="<c:url value='/board/list.do' />" class="btn-cancel">취소</a>
            </div>
        
        </form>
        
    </div>
</section>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />