// com.secure.controller.JoinProcessController.java
package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.secure.framework.Controller;
import com.secure.service.UserService;
import com.secure.service.UserServiceImpl;
import com.secure.vo.UserVO;

public class JoinProcessController implements Controller {
	
	private UserService userService = new UserServiceImpl();

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		// 1. 파라미터 추출 (JoinForm.jsp에서 넘어온 모든 필드)
		String userId = request.getParameter("userId");
		String password = request.getParameter("password");
		String userName = request.getParameter("userName");
		String email = request.getParameter("email");
		
		// 2. UserVO 객체 생성
		UserVO newUser = new UserVO(userId, password, userName, "USER", email); 
        // 🚨 USER 권한은 DAO에서 설정되지만, VO를 채우기 위해 임시로 'USER'를 넣음
		
		// 3. 비즈니스 로직 실행: 회원가입 처리
		userService.joinUser(newUser);
		
		// 4. 회원가입 성공 후 메시지 페이지 또는 메인으로 리다이렉트
		// 회원가입 성공 메시지를 띄우기 위해 request에 메시지 저장
		request.getSession().setAttribute("joinSuccessMsg", "회원가입이 성공적으로 완료되었습니다.");
		
		// 메인 페이지로 리다이렉트
		return "redirect:/index.jsp";
	}
}