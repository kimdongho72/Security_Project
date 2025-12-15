package com.secure.service;

import java.util.List;

import com.secure.vo.BoardVO;
import com.secure.vo.CriteriaVO;

// Service 인터페이스: 비즈니스 로직의 기능을 정의하는 계약서 역할
public interface BoardService {

    /**
     * 게시판 목록을 조회하는 기능
     * @return 게시글 목록 List<BoardVO>
     */
	List<BoardVO> getBoardsWithPaging(CriteriaVO cri);
	int getTotalCount(CriteriaVO cri);
    BoardVO getBoard(int boardId);
    
    /**
     * 게시글을 작성하는 기능
     * @param board 작성할 게시글 정보
     * @return 성공한 행의 개수 (1이면 성공)
     */
    int writeBoard(BoardVO board);
    int deleteBoard(int boardId);
    int updateBoard(BoardVO board);
    public List<BoardVO> getBoardListByWriterId(String writerId) throws Exception;
    
}