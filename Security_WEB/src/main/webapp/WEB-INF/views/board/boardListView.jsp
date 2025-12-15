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

/* 2. 테이블 기본 스타일 */
.board-table {
    width: 100%;
    border-collapse: collapse; 
    margin-bottom: 30px;
}

/* 테이블 헤더 스타일 */
.board-table thead th {
    background-color: #F7F9FC; /* 아주 밝은 회색 배경 */
    color: #003366; 
    padding: 15px 10px;
    text-align: center;
    font-weight: 700;
    border-bottom: 2px solid #003366; 
}
.board-table thead tr th:first-child { text-align: left; padding-left: 20px; } 

/* 테이블 본문 스타일 */
.board-table tbody td {
    padding: 12px 10px;
    text-align: center;
    border-bottom: 1px solid #EEEEEE;
    color: #555555;
}

/* 클릭 가능한 행 스타일 */
.board-table tbody tr.clickable-row {
    cursor: pointer;
}
.board-table tbody tr.clickable-row:hover {
    background-color: #F0F5FA;
}
.board-table tbody tr td:first-child { text-align: left; padding-left: 20px; font-weight: 500; } 

/* 제목 링크 스타일 */
.board-table tbody td a {
    color: #333333;
    text-decoration: none;
    transition: color 0.2s ease;
}
.board-table tbody td a:hover {
    color: #007FFF; 
}

/* 작성자 링크 스타일 */
.board-table tbody td .writer-link {
    color: #0057A0; 
    font-weight: 600;
    text-decoration: underline; 
}
.board-table tbody td .writer-link:hover {
    color: #007FFF;
    text-decoration: none;
}


/* 등록된 게시물 없음 */
.board-table tbody td.no-posts {
    padding: 40px;
    color: #999999;
    font-weight: 500;
}

/* 3. 글쓰기 버튼 스타일 */
.write-btn {
    background-color: #0057A0; 
    color: white;
    padding: 10px 20px;
    border: none;
    border-radius: 5px;
    text-decoration: none;
    font-weight: 600;
    transition: background-color 0.2s ease;
}
.write-btn:hover { background-color: #003366; }

/* 4. 페이징 영역 스타일 */
.pagination-area { text-align: center; margin: 40px 0 20px 0; }
.pagination-area ul { list-style: none; padding: 0; display: inline-block; }
.pagination-area ul li { display: inline; margin: 0 3px; }
.pagination-area ul li a { 
    text-decoration: none; 
    padding: 8px 14px; 
    border: 1px solid #CCCCCC; 
    border-radius: 5px; 
    color: #555555;
    transition: all 0.2s ease;
}
.pagination-area ul li.active a { 
    background-color: #0057A0; 
    color: white; 
    border-color: #0057A0;
    font-weight: 700;
}
.pagination-area ul li a:hover:not(.active a) { background-color: #EEEEEE; }


/* ★★★ 5. 검색 폼 스타일 추가/수정 ★★★ */
.search-form-container {
    padding: 20px 0;
    margin: 20px 0 40px 0;
    text-align: center;
}
.search-form {
    display: inline-flex;
    align-items: center;
    gap: 10px; /* 요소 간격 */
    background-color: #F7F9FC; /* 폼 배경색 */
    padding: 10px 20px;
    border-radius: 8px;
    border: 1px solid #E0E0E0;
    box-shadow: 0 2px 5px rgba(0, 0, 0, 0.05);
}

.search-form select,
.search-form input[type="text"] {
    padding: 8px 12px;
    border: 1px solid #CCCCCC;
    border-radius: 4px;
    font-size: 0.95em;
    transition: border-color 0.2s ease, box-shadow 0.2s ease;
}

.search-form select:focus,
.search-form input[type="text"]:focus {
    border-color: #007FFF;
    box-shadow: 0 0 0 0.2rem rgba(0, 127, 255, 0.25);
    outline: none;
}

.btn-search {
    background-color: #0057A0; /* 메인 블루 */
    color: white;
    padding: 8px 20px;
    border: none;
    border-radius: 4px;
    font-weight: 600;
    cursor: pointer;
    transition: background-color 0.2s ease;
}

.btn-search:hover {
    background-color: #003366; /* 호버 시 진한 남색 */
}
</style>

<%-- ------------------------------------------------------------ --%>
<%-- 3. 게시판 목록 본문 섹션 (HTML/JSTL) --%>
<%-- ------------------------------------------------------------ --%>
<section id="content">
    <div class="container">
        
        <h3 class="content-title">보안 이슈 게시판</h3>
        
        <table class="board-table">
            <thead>
                <tr>
                    <th style="width: 50%">제목</th>
                    <th style="width: 15%">작성자</th>
                    <th style="width: 15%">등록일</th>
                    <th style="width: 10%">조회수</th>
                </tr>
            </thead>
           <tbody>
                <c:forEach var="board" items="${list}"> 
                    <%-- 행 클릭을 위한 data-href 속성 추가 --%>
                    <tr class="clickable-row" data-href="<c:url value='/board/detail.do?boardId=${ board.boardId }' />">
                        <td>
                            <a href="<c:url value='/board/detail.do?boardId=${ board.boardId }' />">
                                ${ board.title }
                            </a>
                        </td>
                        <td>
                            <a href="#" class="writer-link">
                                ${board.writerId}
                            </a>
                        </td>
                        <td>${board.regDate}</td>
                        <td>${board.views}</td>
                    </tr>
                </c:forEach>
                
                <c:if test="${empty list}">
                    <tr>
                        <td colspan="4" class="text-center no-posts">등록된 게시물이 없습니다. 😥</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
        
        <div class="row">
            <div class="col" style="text-align: right;">
                <%-- 🚨 수정: 로그인된 사용자에게만 글쓰기 버튼 노출 🚨 --%>
                <c:if test="${ not empty sessionScope.loginUser }">
                    <a href="<c:url value='/board/writeForm.do' />" class="write-btn">글쓰기</a>
                </c:if>
            </div>
        </div>
        
    </div>
    
    <%-- ★★★ 6. 검색 폼 영역 수정 ★★★ --%>
    <div class="search-form-container">
        <form action="<c:url value='/board/list.do' />" method="get" class="search-form">
            <select name="searchType" style="width: 120px;">
                <option value="T" <c:if test="${pm.cri.searchType eq 'T'}">selected</c:if>>제목</option>
                <option value="W" <c:if test="${pm.cri.searchType eq 'W'}">selected</c:if>>작성자</option>
            </select>
            <input type="text" name="keyword" value="${pm.cri.keyword}" style="width: 250px;" placeholder="검색어를 입력하세요">
            <button type="submit" class="btn-search">검색</button>
            
            <%-- 페이지네이션 유지를 위해 hidden 필드 추가 --%>
            <input type="hidden" name="page" value="${pm.cri.page}" />
            <input type="hidden" name="perPageNum" value="${pm.cri.perPageNum}" />
        </form>
    </div>
    
    <%-- 페이징 영역 --%>
    <div class="pagination-area">
        <ul>
            <c:if test="${pm.prev}">
                <li>
                    <a href="<c:url value='/board/list.do?page=${pm.startPage - 1}' />">이전</a> 
                </li>
            </c:if>

            <c:forEach begin="${pm.startPage}" end="${pm.endPage}" var="pageNum">
                <li <c:if test="${pm.cri.page == pageNum}">class="active"</c:if>>
                    <a href="<c:url value='/board/list.do?page=${pageNum}' />">${pageNum}</a>
                </li>
            </c:forEach>

            <c:if test="${pm.next}">
                <li>
                    <a href="<c:url value='/board/list.do?page=${pm.endPage + 1}' />">다음</a>
                </li>
            </c:if>
        </ul>
    </div>
</section>

<%-- ------------------------------------------------------------ --%>
<%-- 4. 행 클릭 기능 JavaScript (작성자 링크와 충돌 방지 로직 포함) --%>
<%-- ------------------------------------------------------------ --%>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        
        // 🚨 1. 세션 메시지 출력 및 제거 로직 추가 🚨
        const sessionMsg = '${ sessionScope.msg }';
        if (sessionMsg && sessionMsg.trim() !== "") {
            alert(sessionMsg);
            // 메시지를 띄운 후 세션 제거는 스크립틀릿 영역에서 처리됨.
        }
        
        // 'clickable-row' 클래스를 가진 모든 행을 선택 (기존 로직)
        const rows = document.querySelectorAll('.clickable-row');
        
        rows.forEach(row => {
            row.addEventListener('click', function(event) {
                
                // 1. 클릭된 요소가 링크(<a>) 자체이거나 링크의 부모 요소인 경우
                if (event.target.tagName === 'A' || event.target.closest('A')) {
                    event.stopPropagation(); // 이벤트 전파 중단
                    return; 
                }
                
                // 2. 위의 경우가 아니면 (빈 공간을 클릭한 경우)
                const url = this.getAttribute('data-href');
                if (url) {
                    window.location.href = url;
                }
            });
        });
    });
</script>

<%-- 🚨 2. 세션 메시지 즉시 제거 (스크립틀릿 사용) 🚨 --%>
<c:if test="${ not empty sessionScope.msg }">
    <% session.removeAttribute("msg"); %>
</c:if>


<%-- ------------------------------------------------------------ --%>
<%-- 5. 하단 메뉴 인클루드 (footer.jsp) --%>
<%-- ------------------------------------------------------------ --%>
<jsp:include page="/WEB-INF/views/include/footer.jsp" />