<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<div id="main-content" style="max-width: 600px; margin: 50px auto; padding: 30px; border: 1px solid #ddd; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.05);">
    <h2 style="text-align: center; color: #007bff; margin-bottom: 30px;">
        <i class="fas fa-edit" style="margin-right: 10px;"></i> 내 정보 수정
    </h2>

    <%-- 🚨 수정 처리 컨트롤러로 데이터를 보냅니다. --%>
    <form action="${ pageContext.request.contextPath }/user/update.do" method="post"> 
        
        <table class="table" style="width: 100%; border-collapse: separate; border-spacing: 0 10px;">
            <tr>
                <th style="width: 35%; padding: 12px; background-color: #f8f9fa; border: 1px solid #dee2e6; text-align: left;">아이디</th>
                <td style="padding: 12px; border: 1px solid #dee2e6;">
                    ${ user.userId }
                    <%-- 🚨 아이디는 수정 불가하지만, 전송을 위해 숨겨진 필드로 사용 --%>
                    <input type="hidden" name="userId" value="${ user.userId }">
                    <input type="hidden" name="authority" value="${ user.authority }">
                </td>
            </tr>
            <tr>
                <th style="padding: 12px; background-color: #f8f9fa; border: 1px solid #dee2e6; text-align: left;">이름</th>
                <td style="padding: 12px; border: 1px solid #dee2e6;">
                    <input type="text" name="userName" value="${ user.userName }" required
                           style="width: 95%; padding: 8px; border: 1px solid #ccc; border-radius: 4px;">
                </td>
            </tr>
            <tr>
                <th style="padding: 12px; background-color: #f8f9fa; border: 1px solid #dee2e6; text-align: left;">이메일</th>
                <td style="padding: 12px; border: 1px solid #dee2e6;">
                    <input type="email" name="email" value="${ user.email }" required
                           style="width: 95%; padding: 8px; border: 1px solid #ccc; border-radius: 4px;">
                </td>
            </tr>
            <tr>
                <th style="padding: 12px; background-color: #fff3cd; border: 1px solid #dee2e6; text-align: left;">새 비밀번호</th>
                <td style="padding: 12px; border: 1px solid #dee2e6;">
                    <%-- 비밀번호 필드는 비워두고, 변경을 원할 경우에만 입력 --%>
                    <input type="password" name="password" placeholder="변경하려면 입력하세요 (미입력 시 기존 유지)"
                           style="width: 95%; padding: 8px; border: 1px solid #ccc; border-radius: 4px;">
                </td>
            </tr>
        </table>
        
        <div style="text-align: right; margin-top: 25px;">
            <button type="submit" 
                    style="padding: 10px 20px; background-color: #28a745; color: white; border: none; border-radius: 4px; font-weight: 600; cursor: pointer;">
                <i class="fas fa-save"></i> 정보 저장
            </button>
            <a href="${ pageContext.request.contextPath }/user/mypage.do" 
               style="text-decoration: none; padding: 10px 20px; background-color: #6c757d; color: white; border-radius: 4px; font-weight: 600; margin-left: 10px;">
                <i class="fas fa-undo"></i> 취소
            </a>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />