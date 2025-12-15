// com.secure.controller.LogoutController.java

package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.secure.framework.Controller;

public class LogoutController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		HttpSession session = request.getSession(false); // 기존 세션이 없으면 새로 만들지 않음
		
		if (session != null) {
			session.invalidate(); // 세션 무효화
		}
		
		// 메인 페이지로 리다이렉트
		return "redirect:/index.jsp";
	}
}