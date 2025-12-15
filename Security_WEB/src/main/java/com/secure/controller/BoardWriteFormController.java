package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.vo.UserVO; // UserVO import 필요
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; // HttpSession import 필요

public class BoardWriteFormController implements Controller {

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        HttpSession session = request.getSession();
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");

        // 🚨 1. 로그인 체크 로직: 세션에 로그인 정보가 없으면 접근 차단 🚨
        if (loginUser == null) {
            // 사용자에게 메시지를 보여주고 메인 페이지 또는 로그인 페이지로 돌려보냄
        	session.setAttribute("msg", "글쓰기는 로그인 후 이용 가능합니다.");
            
            // TODO: 네 프로젝트의 로그인 경로가 있다면 "redirect:/login.do" 등으로 수정할 것!
            // 지금은 임시로 메인 페이지로 리다이렉트
            return "redirect:/board/list.do";
        }
        
        // 2. 로그인이 되어 있다면 글쓰기 폼으로 이동 허용
        String viewPath = "/WEB-INF/views/board/boardWriteForm.jsp";
        return viewPath; 
    }
}