package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.service.SolutionService;
import com.secure.service.SolutionServiceImpl;
import com.secure.vo.SolutionVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SolutionDetailController implements Controller {

    // Service 초기화 (SolutionServiceImpl은 SolutionDAOImpl을 사용)
    private SolutionService solutionService = new SolutionServiceImpl(); 

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        try {
            // 1. solutionNo 파라미터 획득 및 정수 변환
            String noStr = request.getParameter("solutionNo");
            if (noStr == null || noStr.isEmpty()) {
                // 파라미터가 없으면 목록으로 리다이렉트하거나 오류 페이지 처리
                return "redirect:/solution/list.do"; 
            }
            int solutionNo = Integer.parseInt(noStr);
            
            // 2. Service 호출하여 상세 정보 획득
            SolutionVO solution = solutionService.getSolution(solutionNo);
            
            // 3. request에 "solution"이라는 이름으로 저장
            request.setAttribute("solution", solution);
            
            // 4. 상세 JSP로 포워딩
            // 네 구조는 /WEB-INF/views/solution/solutionDetail.jsp 를 사용한다고 가정
            return "/WEB-INF/views/solution/solutionDetail.jsp";

        } catch (NumberFormatException e) {
            System.out.println("solutionNo 파라미터 오류: " + e.getMessage());
            return "redirect:/solution/list.do";
        } catch (Exception e) {
            e.printStackTrace();
            // DB 오류 등의 경우, 에러 페이지 또는 목록으로 리다이렉트
            return "redirect:/solution/list.do"; 
        }
    }
}