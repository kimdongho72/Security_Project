// com.secure.controller.UserUpdateController.java
package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.secure.framework.Controller;
import com.secure.service.UserService;
import com.secure.service.UserServiceImpl;
import com.secure.vo.UserVO;

public class UserUpdateController implements Controller {

    private UserService userService;

    public UserUpdateController() {
        this.userService = new UserServiceImpl(); 
    }

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

        HttpSession session = request.getSession();
        UserVO loginUser = (UserVO) session.getAttribute("loginUser"); 

        if (loginUser == null) {
            request.setAttribute("msg", "로그인이 필요합니다."); 
            return "redirect:/user/loginForm.do"; 
        }

        // 1. 폼 데이터 파라미터 획득
        String userId = request.getParameter("userId"); 
        String userName = request.getParameter("userName");
        String email = request.getParameter("email");
        String newPassword = request.getParameter("password"); 
        String authority = request.getParameter("authority"); 

        UserVO userToUpdate = new UserVO(userId, newPassword, userName, email, authority);

        // 2. 비밀번호 처리 로직 (새 비밀번호가 없으면 기존 세션 비밀번호 사용)
        if (newPassword == null || newPassword.isEmpty()) {
            userToUpdate.setPassword(loginUser.getPassword());
        } 

        // 3. Service 호출
        int result = userService.updateUserInfo(userToUpdate);

        String url = "";
        if (result > 0) {
            // 4. 성공 시 세션 업데이트 (중요!)
            loginUser.setUserName(userToUpdate.getUserName());
            loginUser.setEmail(userToUpdate.getEmail());

            request.setAttribute("msg", "회원 정보가 성공적으로 수정되었습니다.");
            url = "redirect:/user/mypage.do"; 
        } else {
            request.setAttribute("msg", "회원 정보 수정에 실패했습니다.");
            request.setAttribute("user", userToUpdate); 
            url = "/WEB-INF/views/user/updateForm.jsp";
        }

        return url;
    }
}