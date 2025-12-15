package com.secure.test;

import java.util.List;

import com.secure.dao.BoardDAO;
import com.secure.dao.BoardDAOImpl;
import com.secure.vo.BoardVO;

public class DBTest {

    public static void main(String[] args) {
        
        System.out.println("=== DB 연결 테스트 시작 ===");
        
        // 1. DAO 구현체 객체 생성 (DAOImpl은 SqlSessionTemplate을 사용해 DB 연결 준비를 함)
        BoardDAO dao = new BoardDAOImpl();
        
        // 2. 게시글 전체 조회 테스트 실행
        List<BoardVO> boardList = dao.selectAllBoards();
        
        if (boardList != null && !boardList.isEmpty()) {
            System.out.println("✅ DB 연결 및 조회 성공!");
            System.out.println("총 게시글 수: " + boardList.size() + "개");
            System.out.println("첫 번째 게시글: " + boardList.get(0).toString());
        } else {
            System.out.println("⚠️ DB 연결 성공, 하지만 테이블에 데이터가 없거나 조회 실패.");
            
            // 3. 게시글 삽입(INSERT) 테스트
            BoardVO newBoard = new BoardVO();
            newBoard.setTitle("테스트 제목");
            newBoard.setContent("테스트 내용입니다.");
            newBoard.setWriterId("hr"); // Oracle 계정 ID와 일치해야 함
            
            int insertResult = dao.insertBoard(newBoard);
            
            if (insertResult > 0) {
                System.out.println("✅ 삽입 테스트 성공! 1개 행 추가됨. 다시 조회해 보세요.");
            } else {
                System.out.println("❌ 삽입 테스트 실패. SQL 또는 설정 문제.");
            }
        }
    }
}