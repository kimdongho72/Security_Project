package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.secure.framework.Controller;
import com.secure.vo.UserVO;

public class AdminSolutionFormController implements Controller {

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession();
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");

        // 1. 🚨 권한 체크: ADMIN이 아니면 접근 차단 🚨
        if (loginUser == null || !loginUser.getAuthority().equals("ADMIN")) {
            request.setAttribute("msg", "관리자만 접근 가능합니다.");
            return "redirect:/main.do"; 
        }

        // 2. 솔루션 등록 폼 View 경로 반환
        return "/WEB-INF/views/admin/adminSolutionForm.jsp";
    }
}