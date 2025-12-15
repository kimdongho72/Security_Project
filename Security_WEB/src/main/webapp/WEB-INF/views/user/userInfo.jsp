<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %> <%-- 날짜 포맷을 위해 추가 --%>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<%-- ------------------------------------------------------------ --%>
<%-- 게시물 목록 테이블을 위한 스타일 추가 --%>
<%-- ------------------------------------------------------------ --%>
<style>
/* 기존 스타일은 유지 */
#main-content {
    max-width: 900px; /* 게시물 목록을 위해 너비를 넓힘 */
    margin: 50px auto;
    padding: 30px;
    border: 1px solid #ddd;
    border-radius: 8px;
    box-shadow: 0 4px 8px rgba(0,0,0,0.05);
}

/* 1. 마이페이지 공통 제목 */
.mypage-title {
    text-align: center;
    color: #007bff;
    margin-bottom: 30px;
}

/* 2. 사용자 정보 테이블 스타일 (기존 스타일 유지) */
.table-user-info th, .table-user-info td {
    border: 1px solid #dee2e6;
}

/* 3. 게시물 목록 테이블 스타일 */
.board-list-table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 20px;
    border: 1px solid #dee2e6; /* 전체 테이블 테두리 */
}
.board-list-table th, .board-list-table td {
    padding: 12px;
    text-align: center;
    border: 1px solid #dee2e6; /* 셀 테두리 */
}
.board-list-table th {
    background-color: #f8f9fa;
    font-weight: 600;
}
.board-list-table .title-cell {
    text-align: left;
    padding-left: 20px;
}
.board-list-table .title-cell a {
    color: #007bff;
    text-decoration: none;
}
.board-list-table .title-cell a:hover {
    text-decoration: underline;
}
.board-list-table tr:nth-child(even) {
    background-color: #f7f7f7;
}
.board-list-table tr:hover {
    background-color: #e9ecef;
}
</style>

<div id="main-content">
    <h2 class="mypage-title">
        <i class="fas fa-user-circle" style="margin-right: 10px;"></i> ${ user.userName }님의 마이페이지
    </h2>

    <%-- ------------------------------------------------------------ --%>
    <%-- A. 내 정보 상세 조회 테이블 (기존 코드) --%>
    <%-- ------------------------------------------------------------ --%>
    <h4 style="margin-top: 30px; margin-bottom: 15px; color: #333;">개인 정보</h4>
    <table class="table table-user-info" style="width: 100%; border-collapse: collapse;">
        <tr>
            <th style="width: 30%; padding: 12px; background-color: #f8f9fa; text-align: left;">아이디</th>
            <td style="padding: 12px;">${ user.userId }</td>
        </tr>
        <tr>
            <th style="padding: 12px; background-color: #f8f9fa; text-align: left;">이름</th>
            <td style="padding: 12px;">${ user.userName }</td>
        </tr>
        <tr>
            <th style="padding: 12px; background-color: #f8f9fa; text-align: left;">이메일</th>
            <td style="padding: 12px;">${ user.email }</td>
        </tr>
        <tr>
            <th style="padding: 12px; background-color: #f8f9fa; text-align: left;">권한</th>
            <td style="padding: 12px;">
                <span class="badge" style="background-color: ${ user.authority eq 'ADMIN' ? '#dc3545' : '#17a2b8' }; color: white; padding: 5px 10px; border-radius: 4px;">
                    ${ user.authority }
                </span>
            </td>
        </tr>
    </table>
    
    
    <%-- ------------------------------------------------------------ --%>
    <%-- B. 내가 쓴 게시물 목록 추가 영역 --%>
    <%-- ------------------------------------------------------------ --%>
    <h4 style="margin-top: 40px; margin-bottom: 15px; color: #333; border-bottom: 2px solid #ddd; padding-bottom: 5px;">내가 쓴 게시물 목록</h4>

    <c:choose>
        <c:when test="${ empty myBoardList }">
            <div style="text-align: center; padding: 40px; color: #777; background-color: #f5f5f5; border-radius: 4px;">
                <i class="fas fa-exclamation-circle" style="margin-right: 5px;"></i> 아직 작성하신 게시물이 없습니다.
            </div>
        </c:when>
        <c:otherwise>
            <table class="board-list-table">
                <thead>
                    <tr>
                        <th style="width: 10%;">번호</th>
                        <th style="width: 60%;">제목</th>
                        <th style="width: 15%;">작성일</th>
                        <th style="width: 15%;">조회수</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="board" items="${ myBoardList }">
                        <tr>
                            <td>${ board.boardId }</td>
                            <td class="title-cell">
                                <a href="<c:url value='/board/detail.do?boardId=${ board.boardId }' />">
                                    ${ board.title }
                                </a>
                            </td>
                            <td><fmt:formatDate value="${ board.regDate }" pattern="yyyy-MM-dd"/></td>
                            <td>${ board.views }</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>


    <%-- ------------------------------------------------------------ --%>
    <%-- C. 하단 버튼 영역 --%>
    <%-- ------------------------------------------------------------ --%>
    <div style="text-align: right; margin-top: 40px;">
        <a href="${ pageContext.request.contextPath }/user/updateForm.do" 
           style="text-decoration: none; padding: 10px 20px; background-color: #ffc107; color: #212529; border-radius: 4px; font-weight: 600;">
            <i class="fas fa-edit"></i> 정보 수정
        </a>
        <a href="${ pageContext.request.contextPath }/user/delete.do" 
           style="text-decoration: none; padding: 10px 20px; background-color: #dc3545; color: white; border-radius: 4px; font-weight: 600; margin-left: 10px;"
           onclick="return confirm('정말로 계정을 탈퇴하시겠습니까?');">
            <i class="fas fa-user-slash"></i> 계정 탈퇴
        </a>
    </div>

</div>

<%-- ------------------------------------------------------------ --%>
<%-- 메시지 출력 및 제거 로직 (선택 사항: 만약 메시지가 있다면) --%>
<%-- ------------------------------------------------------------ --%>
<c:if test="${ not empty sessionScope.msg }">
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            alert('${ sessionScope.msg }');
        });
    </script>
    <% session.removeAttribute("msg"); %>
</c:if>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />