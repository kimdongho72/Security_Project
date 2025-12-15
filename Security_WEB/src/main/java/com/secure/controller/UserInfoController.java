package com.secure.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List; // List import 추가

import com.secure.framework.Controller;
import com.secure.vo.UserVO;
import com.secure.vo.BoardVO; // BoardVO import 추가
import com.secure.service.BoardService; // BoardService import 추가
import com.secure.service.BoardServiceImpl; // BoardServiceImpl import 추가

public class UserInfoController implements Controller {

	// 🚨 게시물 목록 조회를 위해 BoardService 의존성 주입
	private BoardService boardService = new BoardServiceImpl();

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		HttpSession session = request.getSession();
		UserVO loginUser = (UserVO) session.getAttribute("loginUser");
		
		// 1. 🚨 권한 체크: 로그인 여부 확인 🚨 (로그인 안 했으면 접근 불가)
		if (loginUser == null) {
			session.setAttribute("msg", "마이페이지는 로그인 후 이용 가능합니다.");
			// 네 프로젝트의 로그인 페이지 경로로 리다이렉트
			return "redirect:/user/loginForm.do"; 
		}
		
		// 2. JSP에서 사용자 정보를 사용할 수 있도록 request에 저장 (userinfo.jsp에서 ${user}로 사용)
		request.setAttribute("user", loginUser);
		
		try {
			// 3. 🚨 내가 쓴 게시물 목록 조회 로직 추가 🚨
			String writerId = loginUser.getUserId();
			List<BoardVO> myBoardList = boardService.getBoardListByWriterId(writerId);
			
			// 4. JSP에서 사용할 수 있도록 request에 저장 (userinfo.jsp에서 ${myBoardList}로 사용)
			request.setAttribute("myBoardList", myBoardList);
			
			// 5. 회원 상세 정보 페이지로 포워딩
			return "/WEB-INF/views/user/userInfo.jsp";
			
		} catch (Exception e) {
			e.printStackTrace();
			session.setAttribute("msg", "회원 정보 또는 게시물 목록을 불러오는 중 오류가 발생했습니다.");
			return "redirect:/board/list.do"; // 오류 시 게시판 목록으로 이동
		}
	}
}