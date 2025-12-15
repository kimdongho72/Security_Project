package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.service.SolutionService;
import com.secure.service.SolutionServiceImpl;
import com.secure.vo.SolutionVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

public class SolutionListController implements Controller {

    private SolutionService solutionService;

    public SolutionListController() {
        this.solutionService = new SolutionServiceImpl();
    }

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        // 1. Service 호출
        List<SolutionVO> list = solutionService.getSolutionList();

        // 2. request에 저장
        request.setAttribute("solutionList", list);

        // 3. JSP 페이지로 포워딩
        return "/WEB-INF/views/solution/solutionList.jsp";
    }
}