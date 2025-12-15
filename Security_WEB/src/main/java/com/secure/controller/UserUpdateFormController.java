// com.secure.controller.UserUpdateFormController.java
package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.secure.framework.Controller;
import com.secure.vo.UserVO;

public class UserUpdateFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// 1. 세션에서 로그인된 사용자 정보 (UserVO)를 "loginUser" 키로 가져옵니다.
		HttpSession session = request.getSession();
		UserVO loginUser = (UserVO) session.getAttribute("loginUser"); 
		
		// 2. 로그인되지 않은 경우 (보안 체크)
		if (loginUser == null) {
			request.setAttribute("msg", "로그인이 필요합니다."); 
			return "redirect:/user/loginForm.do"; 
		}
		
		// 3. 로그인된 경우, 정보를 request에 담아 수정 폼으로 전달합니다.
		request.setAttribute("user", loginUser);
		
		// 4. 수정 폼으로 포워딩
		return "/WEB-INF/views/user/updateForm.jsp"; // 🚨 새 JSP 파일 경로
	}
}