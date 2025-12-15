package com.secure.service;

import java.util.List;

import com.secure.dao.BoardDAO;
import com.secure.dao.BoardDAOImpl;
import com.secure.vo.BoardVO;
import com.secure.vo.CriteriaVO;

// BoardService 인터페이스를 구현한다. (실제 비즈니스 로직 담당)
public class BoardServiceImpl implements BoardService {

    // Service는 DAO에게 DB 작업을 위임해야 하므로, DAO 객체를 사용(의존)한다.
    // (지금은 임시로 바로 객체를 생성하지만, 실제 Spring에서는 "주입(Injection)" 받음)
    private BoardDAO boardDAO = new BoardDAOImpl(); 

   
    
    @Override
    public BoardVO getBoard(int boardId) {
        
        // 1. 조회수 1 증가 (필수 비즈니스 로직)
        boardDAO.updateViews(boardId); 
        
        // 2. 증가된 값을 포함하여 상세 조회 요청 위임
        return boardDAO.selectBoard(boardId); 
    }

    @Override
    public int writeBoard(BoardVO board) {
        // [비즈니스 로직 자리]: 예 - 비속어 필터링, 포인트 지급 로직 등
        
        // DAO에게 DB 삽입을 위임하고 결과를 반환
        return boardDAO.insertBoard(board);
    }
    @Override
    public int deleteBoard(int boardId) {
        return boardDAO.deleteBoard(boardId); // 👈 DAO에 위임
    }
    @Override
    public int updateBoard(BoardVO board) {
        return boardDAO.updateBoard(board); // 👈 DAO에 위임
    }
    @Override
    public List<BoardVO> getBoardsWithPaging(CriteriaVO cri) {
        return boardDAO.selectBoardsWithPaging(cri); // 🌟 DAO에 새 메서드 호출
    }
    @Override
    public int getTotalCount(CriteriaVO cri) {
        // 이 메서드가 통째로 빠져있습니다!
        // 이 자리에 아래 코드를 추가해야 합니다.
        return boardDAO.getTotalCount(cri);
    }
    
    @Override
    public List<BoardVO> getBoardListByWriterId(String writerId) throws Exception {
        // DAO의 해당 메서드를 호출하여 결과 리턴
        return boardDAO.selectBoardListByWriterId(writerId);
    }
}