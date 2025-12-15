// 파일 위치: src/main/java/com/secure/controller/DispatcherServlet.java
package com.secure.controller;

import java.io.IOException;

import com.secure.framework.Controller;
import com.secure.framework.HandlerMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext; // 👈 추가
import jakarta.servlet.ServletException;
// @WebServlet이 없으므로, web.xml의 설정을 따른다.
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @WebServlet("*.do") 어노테이션이 있다면 사용
public class DispatcherServlet extends HttpServlet {

	private HandlerMapping mapping;
    
	@Override
	public void init(ServletConfig config) throws ServletException {
        // 🌟 HandlerMapping에게 ServletContext를 넘겨서 파일 로드를 안정화한다.
        ServletContext context = config.getServletContext(); 
		mapping = new HandlerMapping(context); // 👈 수정
	}

	@Override
	protected void service(HttpServletRequest request, 
							HttpServletResponse response)
								throws ServletException, IOException {
		
		String context = request.getContextPath();
		String uri = request.getRequestURI();
		String key = uri.substring(context.length()); // 요청 커맨드 추출
		System.out.println("요청 uri : " + key);
		
		try {
			
			Controller control = mapping.getController(key);
			if(control != null) {
				String callPage = control.handleRequest(request, response);
				
				if(callPage.startsWith("redirect:")){
					callPage = callPage.substring("redirect:".length());
					response.sendRedirect(request.getContextPath()+ callPage);
					
				}else {
				RequestDispatcher dispatcher = request.getRequestDispatcher(callPage);
				dispatcher.forward(request, response);
			}
			} 
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}