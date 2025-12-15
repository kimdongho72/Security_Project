// com.secure.controller.LoginProcessController.java
package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.service.UserService;
import com.secure.service.UserServiceImpl;
import com.secure.vo.UserVO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginProcessController implements Controller {
	
	private UserService userService;
	
	public LoginProcessController() {
		// 우리가 구현한 Service 구현체를 사용합니다.
		userService = new UserServiceImpl();
	}

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// 1. 파라미터 추출 (loginForm.jsp에서 넘어온 userId, password)
		String userId = request.getParameter("userId");
		String password = request.getParameter("password");
		
		// 2. 비즈니스 로직 실행: 인증 처리
		// Service에서 ID/PW를 이용해 DB에 일치하는 사용자가 있는지 확인합니다.
		UserVO userVO = userService.authenticate(userId, password);
		
		String url = "";

		if(userVO != null) {
			// 3. 로그인 성공: 세션에 UserVO 저장
			HttpSession session = request.getSession();
			// ⭐⭐ 이 userVO 객체를 통해 로그인 상태와 사용자 정보를 관리합니다. ⭐⭐
			session.setAttribute("loginUser", userVO);
			
			// 4. 게시판 목록으로 리다이렉트
			url = "redirect:/board/list.do" ; 
		} else {
			// 5. 로그인 실패: 로그인 폼으로 리다이렉트
			// 실패 메시지를 띄우기 위해 임시로 세션에 실패 플래그를 저장합니다.
			request.getSession().setAttribute("loginFail", true); 
			url = "redirect:/user/loginForm.do"; 
		}
		
		return url;
	}

}