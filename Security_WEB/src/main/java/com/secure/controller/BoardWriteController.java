package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.service.BoardService;
import com.secure.service.BoardServiceImpl;
import com.secure.vo.BoardVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BoardWriteController implements Controller {

    // Service 객체 준비
    private BoardService boardService = new BoardServiceImpl(); 

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        // 1. 폼 데이터 받기
        request.setCharacterEncoding("UTF-8"); // POST 요청 한글 처리 필수
        String title = request.getParameter("title");
        String writerId = request.getParameter("writerId");
        String content = request.getParameter("content");
        
        // 2. VO(Value Object)에 데이터 담기
        BoardVO board = new BoardVO();
        board.setTitle(title);
        board.setWriterId(writerId);
        board.setContent(content);
        
        // 3. 비즈니스 로직 실행 (Service에게 DB 저장을 위임)
        int result = boardService.writeBoard(board);
        
        // 4. 처리 결과에 따른 View 반환 (성공 시 목록으로 리다이렉트)
        if (result > 0) {
            // DB에 성공적으로 저장했으면 목록 화면으로 '리다이렉트'
            // 리다이렉트 접두사를 사용해야 DispatcherServlet이 sendRedirect()를 호출함
            return "redirect:/board/list.do"; 
        } else {
            // 실패 시 에러 페이지나 폼으로 돌아가도록 처리할 수 있음 (일단 임시로 처리)
            request.setAttribute("msg", "게시글 등록에 실패했습니다.");
            return "/WEB-INF/views/error.jsp"; // 임시 에러 페이지로 포워딩
        }
    }
}