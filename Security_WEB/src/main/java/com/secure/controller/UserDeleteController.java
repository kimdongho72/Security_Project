// com.secure.controller.UserDeleteController.java
package com.secure.controller;
import com.secure.framework.Controller;
import com.secure.service.UserService;
import com.secure.service.UserServiceImpl;
import com.secure.vo.UserVO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
//... 필요한 import 문들

public class UserDeleteController implements Controller {

    private UserService userService;

    public UserDeleteController() {
        this.userService = new UserServiceImpl(); 
    }

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

        HttpSession session = request.getSession(false); // 세션이 없으면 새로 만들지 않음
        
        // 1. 로그인 확인
        if (session == null || session.getAttribute("loginUser") == null) {
            request.setAttribute("msg", "로그인이 필요합니다.");
            return "redirect:/user/loginForm.do";
        }
        
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        String userId = loginUser.getUserId();
        
        // 2. Service 호출 (DB 삭제)
        int result = userService.deleteUser(userId);
        
        String url = "";
        if (result > 0) {
            // 3. 탈퇴 성공 시: 세션 무효화 (핵심!)
            session.invalidate(); 
            request.setAttribute("msg", "회원 탈퇴가 성공적으로 완료되었습니다.");
            url = "redirect:/board/list.do"; // 게시판 목록(메인)으로 리다이렉트
        } else {
            request.setAttribute("msg", "회원 탈퇴에 실패했습니다.");
            url = "redirect:/user/mypage.do";
        }

        return url;
    }
}