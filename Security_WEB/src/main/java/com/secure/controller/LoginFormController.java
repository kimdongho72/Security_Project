// com.secure.controller.LoginFormController.java

package com.secure.controller; // 👈 패키지 이름이 정확한가?

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.secure.framework.Controller;

public class LoginFormController implements Controller { // 👈 클래스 이름이 정확한가?

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		return "/WEB-INF/views/user/loginForm.jsp";
		 //"/user/loginForm.jsp"; 
	}
}