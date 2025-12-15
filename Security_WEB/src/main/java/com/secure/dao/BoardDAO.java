 package com.secure.dao;

import java.util.List;

import com.secure.vo.BoardVO;
import com.secure.vo.CriteriaVO;

public interface BoardDAO {

    /**
     * 전체 게시글을 DB에서 조회하는 기능 정의 (Read)
     * @return 게시글 목록 List<BoardVO>
     */
    List<BoardVO> selectAllBoards();
    BoardVO selectBoard(int boardId);
    int updateViews(int boardId);
    /**
     * 게시글을 DB에 삽입하는 기능 정의 (Create)
     */
    int insertBoard(BoardVO board);
    int deleteBoard(int boardId);
    int updateBoard(BoardVO board);
    List<BoardVO> selectBoardsWithPaging(CriteriaVO cri);
    int getTotalCount(CriteriaVO cri);
    public List<BoardVO> selectBoardListByWriterId(String writerId);
    // 여기에 updateBoard, deleteBoard 메소드도 추가될 예정
}