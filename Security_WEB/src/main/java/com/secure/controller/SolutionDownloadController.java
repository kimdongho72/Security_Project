package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.secure.framework.Controller;

public class SolutionDownloadController implements Controller {

    // DB 로직을 포기했으므로 Service 의존성 제거

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        // 1. 파라미터 추출
        String solutionNo = request.getParameter("solutionNo");
        String solutionTitle = request.getParameter("solutionTitle");
        
        // 2. View에 전달할 파일명 가공
        String fileName = "Unknown Solution.zip";
        if (solutionTitle != null && !solutionTitle.isEmpty()) {
            // 그럴듯한 파일 이름
            fileName = solutionTitle + ".zip"; 
        }

        // 3. View에서 사용할 데이터를 request 속성에 담기 (네 프레임워크의 일반적인 방식)
        request.setAttribute("fileName", fileName);
        request.setAttribute("solutionNo", solutionNo); 
        
        // 4. DB 로직 처리 없이 바로 View 경로(String) 반환
        // 🚨 네 View Resolver 설정에 맞게 경로를 지정해야 해.
        // 예를 들어, /WEB-INF/views/solution/download.jsp 로 가정할게.
        return "/WEB-INF/views/solution/download.jsp";
    }
}