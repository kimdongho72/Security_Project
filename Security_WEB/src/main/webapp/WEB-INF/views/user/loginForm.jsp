<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<div id="main-content" style="max-width: 400px; margin: 50px auto; padding: 30px; border: 1px solid #ddd; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.05);">
    <h2 style="text-align: center; color: #003366; margin-bottom: 25px;">
        <i class="fas fa-lock" style="margin-right: 10px;"></i> 로그인
    </h2>

    <%-- 🚨 로그인 실패 메시지 표시 (LoginProcessController에서 설정한 세션 값 사용) --%>
    <c:if test="${ not empty sessionScope.loginFail }">
        <div style="color: #D32F2F; background-color: #FFEBEE; border: 1px solid #EF9A9A; padding: 10px; margin-bottom: 15px; border-radius: 4px; text-align: center;">
            아이디 또는 비밀번호가 올바르지 않습니다.
        </div>
        <%-- 세션에 저장된 실패 플래그 삭제 --%>
        <c:remove var="loginFail" scope="session"/>
    </c:if>

    <%-- 🚨 중요: form action은 LoginProcessController 매핑 경로와 일치해야 함 🚨 --%>
    <form action="${ pageContext.request.contextPath }/user/login.do" method="post">
        
        <div style="margin-bottom: 20px;">
            <label for="userId" style="display: block; font-weight: 600; color: #555;">아이디</label>
            <input type="text" id="userId" name="userId" class="form-control" placeholder="아이디를 입력하세요" required
                   style="width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; margin-top: 5px;">
        </div>

        <div style="margin-bottom: 30px;">
            <label for="password" style="display: block; font-weight: 600; color: #555;">비밀번호</label>
            <input type="password" id="password" name="password" class="form-control" placeholder="비밀번호를 입력하세요" required
                   style="width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; margin-top: 5px;">
        </div>

        <button type="submit" 
                style="width: 100%; padding: 12px; background-color: #0057A0; color: white; border: none; border-radius: 4px; font-weight: 700; cursor: pointer; transition: background-color 0.3s;">
            로그인
        </button>
        
        <p style="text-align: center; margin-top: 20px; font-size: 0.9em;">
            계정이 없으신가요? 
            <a href="${ pageContext.request.contextPath }/user/joinForm.do" style="color: #007FFF; text-decoration: none; font-weight: 600;">회원가입</a>
        </p>
    </form>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />