<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<div id="main-content" style="max-width: 500px; margin: 50px auto; padding: 30px; border: 1px solid #ddd; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.05);">
    <h2 style="text-align: center; color: #003366; margin-bottom: 25px;">
        <i class="fas fa-user-plus" style="margin-right: 10px;"></i> 회원가입
    </h2>

    <%-- 🚨 중요: form action은 JoinProcessController 매핑 경로와 일치해야 함 🚨 --%>
    <form action="${ pageContext.request.contextPath }/user/join.do" method="post">
        
        <div style="margin-bottom: 20px;">
            <label for="userId" style="display: block; font-weight: 600; color: #555;">아이디</label>
            <input type="text" id="userId" name="userId" class="form-control" placeholder="아이디를 입력하세요" required
                   style="width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; margin-top: 5px;">
        </div>

        <div style="margin-bottom: 20px;">
            <label for="password" style="display: block; font-weight: 600; color: #555;">비밀번호</label>
            <input type="password" id="password" name="password" class="form-control" placeholder="비밀번호를 입력하세요" required
                   style="width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; margin-top: 5px;">
        </div>

        <div style="margin-bottom: 20px;">
            <label for="userName" style="display: block; font-weight: 600; color: #555;">이름</label>
            <input type="text" id="userName" name="userName" class="form-control" placeholder="이름을 입력하세요" required
                   style="width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; margin-top: 5px;">
        </div>

        <div style="margin-bottom: 30px;">
            <label for="email" style="display: block; font-weight: 600; color: #555;">이메일</label>
            <input type="email" id="email" name="email" class="form-control" placeholder="이메일을 입력하세요" required
                   style="width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; margin-top: 5px;">
        </div>

        <button type="submit" 
                style="width: 100%; padding: 12px; background-color: #009688; color: white; border: none; border-radius: 4px; font-weight: 700; cursor: pointer; transition: background-color 0.3s;">
            가입하기
        </button>
        
    </form>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />tml>