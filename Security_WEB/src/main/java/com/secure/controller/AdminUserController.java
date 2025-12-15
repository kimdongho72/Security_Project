package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

import com.secure.framework.Controller;
import com.secure.service.UserService;
import com.secure.service.UserServiceImpl;
import com.secure.vo.UserVO;

public class AdminUserController implements Controller {

    private UserService userService;

    public AdminUserController() {
        this.userService = new UserServiceImpl(); 
    }

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession();
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");

        // 1. 🚨 권한 체크: ADMIN이 아니면 접근 차단 🚨
        if (loginUser == null || !loginUser.getAuthority().equals("ADMIN")) {
            request.setAttribute("msg", "관리자만 접근 가능합니다.");
            return "redirect:/main.do"; 
        }

        // 2. 모든 회원 목록 조회
        List<UserVO> userList = userService.getAllUsers(); 

        // 3. View에 목록 전달
        request.setAttribute("userList", userList);
        
        // 4. View 경로 반환
        return "/WEB-INF/views/admin/adminUserList.jsp";
    }
}