// Controller.java (올바른 코드)
package com.secure.framework;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface Controller { // 👈 반드시 'interface' 여야 함!
    
	String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception;
}