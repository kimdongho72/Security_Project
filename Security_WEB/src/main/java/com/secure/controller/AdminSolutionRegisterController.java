package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.secure.framework.Controller;
import com.secure.service.SolutionService;
import com.secure.service.SolutionServiceImpl;
import com.secure.vo.SolutionVO;
import com.secure.vo.UserVO;

public class AdminSolutionRegisterController implements Controller {

    private SolutionService solutionService;

    public AdminSolutionRegisterController() {
        // 기존의 SolutionService 구현체를 사용
        this.solutionService = new SolutionServiceImpl();
    }

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession();
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");

        // 1. 🚨 권한 체크: ADMIN이 아니면 접근 차단 🚨
        if (loginUser == null || !loginUser.getAuthority().equals("ADMIN")) {
            request.setAttribute("msg", "관리자만 접근 가능합니다.");
            return "redirect:/list.co"; 
        }

        // 2. POST 데이터 추출
        String title = request.getParameter("title");
        String version = request.getParameter("version");
        String description = request.getParameter("description");
        String fileName = request.getParameter("fileName");
        
        // 3. SolutionVO 객체 생성 및 데이터 설정
        SolutionVO solution = new SolutionVO();
        solution.setTitle(title);
        solution.setVersion(version);
        solution.setDescription(description);
        solution.setFileName(fileName);
        
        // 🚨 DB에 파일명을 등록하지 않으므로, fileName은 임시로 'N/A' 또는 null 처리
      
        
        // 🚨 등록자는 로그인한 관리자 ID로 설정 🚨
        solution.setUserId(loginUser.getUserId()); 
        
        try {
            // 4. Service를 통해 DB에 저장
            solutionService.registerSolution(solution);
            
            // 5. 성공 메시지 설정 후 목록 페이지로 리다이렉트
            session.setAttribute("msg", "솔루션 '" + title + "'이 성공적으로 등록되었습니다.");
            return "redirect:/solution/list.do"; 
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "솔루션 등록 중 오류가 발생했습니다: " + e.getMessage());
            // 에러 발생 시 등록 폼으로 다시 포워딩 (에러 메시지와 함께)
            return "/WEB-INF/views/admin/adminSolutionForm.jsp"; 
        }
    }
}