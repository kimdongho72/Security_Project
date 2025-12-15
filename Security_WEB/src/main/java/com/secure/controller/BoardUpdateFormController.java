package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.service.BoardService;
import com.secure.service.BoardServiceImpl;
import com.secure.vo.BoardVO;
import com.secure.vo.UserVO; // UserVO import 필요
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; // HttpSession import 필요

public class BoardUpdateFormController implements Controller {

	// Service 레이어 의존성 주입 (이전 코드와 동일하게 유지)
	private BoardService boardService = new BoardServiceImpl(); 

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        HttpSession session = request.getSession();
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");

        // 1. 🚨 1단계 권한 체크: 로그인 여부 확인 🚨
        if (loginUser == null) {
            session.setAttribute("msg", "게시물 수정은 로그인 후 이용 가능합니다.");
            return "redirect:/board/list.do"; 
        }
        
        // 2. 요청 파라미터 받기 및 유효성 검사
        String boardIdStr = request.getParameter("boardId");
        int boardId = 0; 

        try {
            if (boardIdStr != null && !boardIdStr.isEmpty()) {
                boardId = Integer.parseInt(boardIdStr);
            }
        } catch (NumberFormatException e) {
            // ID가 숫자가 아니면 0으로 처리됨
        }
        
        // ID가 없으면 목록으로 돌려보냄
        if (boardId == 0) {
            session.setAttribute("msg", "수정할 게시물 번호가 유효하지 않습니다.");
            System.out.println("🚨[경고] boardId가 유효하지 않아 목록으로 리다이렉트합니다.");
            return "redirect:/board/list.do"; 
        }

        try {
            // 3. 비즈니스 로직 실행: 게시글 상세 정보 조회
            // 주의: 수정 폼에서는 조회수를 증가시키면 안 되므로, getBoard()가 조회수 증가를 포함한다면
            // 여기서는 조회수 증가 없는 별도의 메소드를 사용해야 함. 여기서는 getBoard()가 VO를 리턴한다고 가정.
            BoardVO board = boardService.getBoard(boardId);
            
            if (board == null) {
                session.setAttribute("msg", "존재하지 않는 게시물입니다.");
                return "redirect:/board/list.do"; 
            }
            
            // 4. 🚨 2단계 권한 체크: 소유권 확인 (작성자 ID vs 로그인 유저 ID) 🚨
            if (!loginUser.getUserId().equals(board.getWriterId())) {
                session.setAttribute("msg", "본인이 작성한 게시물만 수정할 수 있습니다.");
                
                // 권한이 없으면 해당 게시물 상세 페이지로 돌려보냄
                return "redirect:/board/detail.do?boardId=" + boardId; 
            }

            // 5. 모든 체크를 통과하면 결과 데이터를 Request에 저장하고 수정 폼 View 경로 반환
            request.setAttribute("board", board);
            return "/WEB-INF/views/board/boardUpdateForm.jsp";
            
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("msg", "게시물 수정 정보를 불러오는 중 서버 오류가 발생했습니다.");
            return "redirect:/board/list.do";
        }
    }
}