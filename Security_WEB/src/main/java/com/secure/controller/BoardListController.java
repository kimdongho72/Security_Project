package com.secure.controller;

import java.util.List;

import com.secure.framework.Controller;
import com.secure.service.BoardService;
import com.secure.service.BoardServiceImpl;
import com.secure.vo.BoardVO;
import com.secure.vo.CriteriaVO;
import com.secure.vo.PageMakerVO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BoardListController implements Controller {
    
	private BoardService boardService = new BoardServiceImpl();

    public BoardListController() { 
    }
    
	@Override
    public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        // 1. 요청 파라미터 받기 (검색 및 페이징 조건)
        CriteriaVO cri = new CriteriaVO();
        
        String pageParam = request.getParameter("page");
        String perPageParam = request.getParameter("perPageNum");
        
        // 🚨🚨🚨 [검색 파라미터 읽기] 🚨🚨🚨
        String searchType = request.getParameter("searchType");
        String keyword = request.getParameter("keyword");
        
        // 검색 조건 설정
        // keyword가 있을 때만 searchType도 함께 설정
        if (keyword != null && !keyword.isEmpty()) {
            cri.setKeyword(keyword);
            
            // searchType이 유효할 때만 설정. (기본은 T 또는 W)
            if (searchType != null && !searchType.isEmpty()) {
                cri.setSearchType(searchType);
            }
        }
        
        // 페이지 번호 설정
        if (pageParam != null && !pageParam.isEmpty()) {
            cri.setPage(Integer.parseInt(pageParam));
        }
        // 페이지당 글 개수 설정 (필요하다면)
        if (perPageParam != null && !perPageParam.isEmpty()) {
            cri.setPerPageNum(Integer.parseInt(perPageParam));
        }

        // 2. 비즈니스 로직 실행: 게시글 목록 조회
        List<BoardVO> list = boardService.getBoardsWithPaging(cri);
        
        // 3. 페이지 정보(PageMaker) 계산
        PageMakerVO pm = new PageMakerVO(cri);
        // 검색 조건에 맞는 글만 세도록 getTotalCount(cri)를 호출
        pm.setTotalCount(boardService.getTotalCount(cri)); 

        // 4. 데이터 저장
        request.setAttribute("list", list);
        request.setAttribute("pm", pm);
        
        // 5. View 리턴
        return "/WEB-INF/views/board/boardListView.jsp";
    }
}