// com.secure.controller.JoinFormController.java
package com.secure.controller;

import com.secure.framework.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JoinFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		System.out.println("[JoinFormController] 요청 성공, JSP 포워딩 시도...");
		// 폼 페이지로 이동 (WEB-INF/views/user/joinForm.jsp)
		return "/WEB-INF/views/user/joinForm.jsp";
	}
}