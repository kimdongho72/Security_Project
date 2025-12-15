package com.secure.controller;

import com.secure.framework.Controller;
import com.secure.service.BoardService;
import com.secure.service.BoardServiceImpl;
import com.secure.vo.BoardVO; // BoardVO import 추가
import com.secure.vo.UserVO;   // UserVO import 추가
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; // HttpSession import 추가

public class BoardDeleteController implements Controller {

    private BoardService boardService = new BoardServiceImpl(); 

    @Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        HttpSession session = request.getSession();
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");

        // 1. 🚨 1단계 권한 체크: 로그인 여부 확인 🚨
        if (loginUser == null) {
            session.setAttribute("msg", "게시물 삭제는 로그인 후 이용 가능합니다.");
            return "redirect:/board/list.do"; 
        }

        // 2. 요청 파라미터 받기 (게시글 ID)
        String boardIdStr = request.getParameter("boardId");
        int boardId = 0;

        try {
            if (boardIdStr != null && !boardIdStr.isEmpty()) {
                boardId = Integer.parseInt(boardIdStr);
            }
        } catch (NumberFormatException e) {
            // boardId가 유효하지 않으면 목록으로 돌려보냄
            session.setAttribute("msg", "삭제할 게시물 번호가 유효하지 않습니다.");
            return "redirect:/board/list.do";
        }
        
        if (boardId == 0) {
            session.setAttribute("msg", "삭제할 게시물 번호가 누락되었습니다.");
            return "redirect:/board/list.do";
        }

        try {
            // 3. 게시글 상세 정보 조회 (소유권 체크를 위해 필수)
            BoardVO board = boardService.getBoard(boardId); 
            
            if (board == null) {
                session.setAttribute("msg", "존재하지 않는 게시물입니다.");
                return "redirect:/board/list.do"; 
            }
            
            // 4. 🚨 2단계 권한 체크: 소유권 확인 (작성자 ID vs 로그인 유저 ID) 🚨
            if (!loginUser.getUserId().equals(board.getWriterId())) {
                session.setAttribute("msg", "본인이 작성한 게시물만 삭제할 수 있습니다.");
                
                // 권한이 없으면 해당 게시물 상세 페이지로 돌려보냄
                return "redirect:/board/detail.do?boardId=" + boardId; 
            }

            // 5. 모든 체크 통과: 삭제 로직 실행
            boardService.deleteBoard(boardId); 
            session.setAttribute("msg", boardId + "번 게시물이 성공적으로 삭제되었습니다.");
            
            // 6. 목록 페이지로 리다이렉트
            return "redirect:/board/list.do";
            
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("msg", "게시물 삭제 처리 중 서버 오류가 발생했습니다.");
            return "redirect:/board/list.do";
        }
    }
}