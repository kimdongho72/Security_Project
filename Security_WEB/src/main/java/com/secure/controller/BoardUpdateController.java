package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.service.BoardService;
import com.secure.service.BoardServiceImpl;
import com.secure.vo.BoardVO;
import com.secure.vo.UserVO;   // UserVO import 추가
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; // HttpSession import 추가

public class BoardUpdateController implements Controller {

    private BoardService boardService = new BoardServiceImpl(); 

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        HttpSession session = request.getSession();
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");

        // 1. 🚨 1단계 권한 체크: 로그인 여부 확인 🚨
        if (loginUser == null) {
            session.setAttribute("msg", "게시물 수정 처리는 로그인 후 이용 가능합니다.");
            return "redirect:/board/list.do"; 
        }

        // 2. 요청 파라미터 받기
        String boardIdStr = request.getParameter("boardId");
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        
        int boardId = 0;
        try {
            if (boardIdStr != null && !boardIdStr.isEmpty()) {
                 boardId = Integer.parseInt(boardIdStr); 
            }
        } catch (NumberFormatException e) {
        	// ID가 유효하지 않으면 메시지를 세션에 담고 목록으로 리다이렉트
            session.setAttribute("msg", "유효하지 않은 게시물 ID입니다.");
            return "redirect:/board/list.do";
        }
        
        if (boardId == 0) {
            session.setAttribute("msg", "수정할 게시물 ID가 누락되었습니다.");
            return "redirect:/board/list.do"; 
        }

        try {
            // 3. 🚨 2단계 권한 체크를 위한 기존 게시물 조회 🚨
            BoardVO existingBoard = boardService.getBoard(boardId);
            
            if (existingBoard == null) {
                session.setAttribute("msg", "존재하지 않는 게시물은 수정할 수 없습니다.");
                return "redirect:/board/list.do"; 
            }
            
            // 4. 🚨 2단계 권한 체크: 소유권 확인 🚨
            if (!loginUser.getUserId().equals(existingBoard.getWriterId())) {
                session.setAttribute("msg", "본인이 작성한 게시물만 수정할 수 있습니다.");
                return "redirect:/board/detail.do?boardId=" + boardId; 
            }

            // 5. VO 객체에 데이터 설정 (수정할 내용 및 ID)
            BoardVO board = new BoardVO();
            board.setBoardId(boardId);
            board.setTitle(title);
            board.setContent(content);
            // 작성자 ID는 DB에서 변경될 수 없지만, 혹시 모를 로직 충돌을 막기 위해 현재 로그인 유저 ID로 설정
            board.setWriterId(loginUser.getUserId()); 
            
            // 6. 비즈니스 로직 실행: 게시글 수정
            int result = boardService.updateBoard(board);

            // 7. 결과에 따른 리다이렉트 및 메시지 설정
            if (result > 0) {
                // 🌟 수정 성공: 메시지를 세션에 담고 상세 보기 페이지로 리다이렉트 🌟
                session.setAttribute("msg", boardId + "번 게시물이 성공적으로 수정되었습니다.");
                return "redirect:/board/detail.do?boardId=" + boardId;
            } else {
                // 🚨 수정 실패 (DAO가 0을 반환): DB 오류 가능성
                session.setAttribute("msg", "게시물 수정 중 오류가 발생했습니다. DB를 확인하세요.");
                return "redirect:/board/detail.do?boardId=" + boardId;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("msg", "게시물 수정 처리 중 서버 오류가 발생했습니다.");
            return "redirect:/board/list.do";
        }
    }
}