package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.service.BoardService;
import com.secure.service.BoardServiceImpl;
import com.secure.vo.BoardVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BoardDetailController implements Controller {

    private BoardService boardService = new BoardServiceImpl(); 

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        // 1. 요청 파라미터 받기 (게시글 ID)
        // 목록에서 제목 클릭 시 URL에 붙어오는 'boardId'를 받는다. 예: detail.do?boardId=10
        String boardIdStr = request.getParameter("boardId");
        
        if (boardIdStr == null || boardIdStr.isEmpty()) {
            // ID가 없으면 에러 처리 (필수)
            request.setAttribute("msg", "잘못된 요청입니다. 게시글 ID가 필요합니다.");
            return "/WEB-INF/views/error.jsp";
        }
        
        int boardId = Integer.parseInt(boardIdStr);
        
        // 2. 비즈니스 로직 실행: 게시글 상세 정보 조회
        BoardVO board = boardService.getBoard(boardId);
        if (board == null) {
            // 게시글이 존재하지 않으면 목록으로 돌려보냄
            System.out.println("🚨[경고] DB에서 게시글 ID " + boardId + "를 찾지 못했습니다.");
            request.setAttribute("msg", "존재하지 않는 게시글입니다.");
            // 에러 페이지가 있다면 에러 페이지로, 없으면 목록으로 리다이렉트
            return "redirect:/board/list.do"; 
        }
        
        // 3. 결과 데이터를 Request에 저장
        request.setAttribute("board", board);
        
        // 4. 상세 보기 View 경로 반환
        return "/WEB-INF/views/board/boardDetailView.jsp";
    }
}