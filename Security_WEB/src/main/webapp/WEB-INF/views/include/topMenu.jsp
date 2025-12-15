<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<table style="width: 100%; border-collapse: collapse; background-color: #FFFFFF; border-bottom: 5px solid #003366;">
	<tr>
		<%-- 로고 영역 (1열) --%>
		<td rowspan="2" style="width: 350px; height: 150px; padding: 15px 40px 15px 40px; vertical-align: middle;">
			<%-- 로고 클릭 시 메인 페이지로 이동 --%>
			<a href="${ pageContext.request.contextPath }/index.jsp" style="display: block; height: 100%;">
				<img src="${ pageContext.request.contextPath }/images/DongSecureLogo.png" 
					alt="동시큐언시 로고" 
					style="max-height: 120px; width: auto; vertical-align: middle;">
			</a>
		</td>
		
		<%-- 1행: 사용자 상태 표시 및 뽀빠이 영역 (2열 상단) --%>
		<td align="right" style="padding: 10px 40px 0 0; font-size: 0.9em; color: #555555; font-family: 'Malgun Gothic', 'Arial', sans-serif;">
            
            <%-- 🚨 1. 관리자 뽀빠이 이미지 버튼 (테이블 영역 내부에 배치) 🚨 --%>
            <c:if test="${ not empty loginUser && loginUser.authority eq 'ADMIN' }">
                <a href="${ pageContext.request.contextPath }/admin/userList.do" 
                   style="margin-right: 20px; display: inline-block; vertical-align: middle; opacity: 0.1; transition: opacity 0.3s;"
                   id="admin-popeye-link"
                   title="관리자 페이지 (클릭)">
                    <img src="${ pageContext.request.contextPath }/images/admin.png" 
                         alt="관리자 전용" 
                         style="width: 30px; height: 30px; vertical-align: middle;">
                </a>
            </c:if>
            
            <%-- 사용자 상태 표시 --%>
			<c:choose><c:when test="${ empty loginUser }">
					<span style="font-weight: bold; color: #003366;">Guest 모드</span>로 사용중입니다.
				</c:when><c:otherwise> 
					<span style="font-weight: bold; color: #003366;">${ loginUser.userName }</span>(${ loginUser.userId })님 로그인 중...
				</c:otherwise></c:choose>
		</td>
	</tr>
	
	<%-- 2행: 메인 메뉴 및 인증 메뉴 (2열 하단) --%>
	<tr>
		<td align="right" style="padding: 0 40px 20px 0; font-weight: 700; font-size: 1.1em; font-family: 'Malgun Gothic', 'Arial', sans-serif;">
			
			<%-- 🚨 2. (선택 사항: 뽀빠이를 메뉴와 분리하기 위해 기존 관리자 메뉴는 주석 처리) 🚨
			<c:if test="${ not empty loginUser and loginUser.authority eq 'ADMIN' }">
				<a href="${ pageContext.request.contextPath }/admin/userList.do" style="color: #007FFF; text-decoration: none; margin-left: 25px;">관리자</a> 
				<span style="color: #AAAAAA; margin-left: 5px;">|</span>
			</c:if>
            --%>
            
			<a href="${ pageContext.request.contextPath }/solution/list.do" style="color: #003366; text-decoration: none; margin-left: 25px;">솔루션 목록</a> 
			<span style="color: #AAAAAA; margin-left: 5px;">|</span>
			
			<a href="${ pageContext.request.contextPath }/board/list.do" style="color: #003366; text-decoration: none; margin-left: 25px;">게시판</a> 
			<span style="color: #AAAAAA; margin-left: 5px;">|</span>
			
			<c:choose><c:when test="${ empty loginUser }">
					<a href="${ pageContext.request.contextPath }/user/joinForm.do" style="color: #003366; text-decoration: none; margin-left: 25px;">회원가입</a> 
					<span style="color: #AAAAAA; margin-left: 5px;">|</span> 
					<a href="${ pageContext.request.contextPath }/user/loginForm.do" style="color: #007FFF; text-decoration: none; margin-left: 25px;">로그인</a>
				</c:when><c:otherwise>
					<a href="${ pageContext.request.contextPath }/user/mypage.do" style="color: #003366; text-decoration: none; margin-left: 25px;">마이페이지</a> 
					<span style="color: #AAAAAA; margin-left: 5px;">|</span> 
					<a href="${ pageContext.request.contextPath }/user/logout.do" style="color: #888888; text-decoration: none; margin-left: 25px;">로그아웃</a>
				</c:otherwise></c:choose>
		</td>
	</tr>
</table>

<%-- 🚨 3. 뽀빠이 이미지 상호작용 JavaScript 🚨 --%>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        const popeye = document.getElementById('admin-popeye-link');
        if (popeye) {
            // 마우스 이벤트 리스너를 추가하여 opacity 조정
            popeye.addEventListener('mouseenter', function() {
                popeye.style.opacity = '1.0'; // 마우스 올리면 선명하게
            });
            popeye.addEventListener('mouseleave', function() {
                popeye.style.opacity = '0.1'; // 마우스 떼면 다시 희미하게
            });
        }
    });
</script>