package com.secure.dao;

import java.util.List;

// MyBatis의 핵심 객체: 쿼리를 실행하는 역할
import org.apache.ibatis.session.SqlSession;

// DB 연결 공장
import com.secure.config.SqlSessionTemplate;
// 데이터 운반 객체
import com.secure.vo.BoardVO;
import com.secure.vo.CriteriaVO; 

// BoardDAO 인터페이스를 구현(implements)한다.
public class BoardDAOImpl implements BoardDAO {

    // --- 1. selectAllBoards() 구현 (조회) ---
    @Override
    public List<BoardVO> selectAllBoards() {
        // SqlSession 객체는 DB 트랜잭션 단위로 사용되므로, 메소드가 호출될 때마다 새로 받아옴
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession(); 
        List<BoardVO> list = null;
        
        try {
            // 이 구문이 DB에 쿼리를 날리는 핵심 코드!
            String statement = "com.secure.dao.BoardDAO.selectAllBoards"; 
            
            // sqlSession.selectList(): 여러 개의 결과를 조회할 때 사용
            list = sqlSession.selectList(statement);
            
        } catch (Exception e) {
            e.printStackTrace(); // 에러 발생 시 콘솔에 출력
        } finally {
            // 자원 반납: DB 연결이 끝났으니 반드시 SqlSession을 닫아줘야 함 (Connection.close()와 유사)
            sqlSession.close();
        }
        return list;
    }

    @Override
    public int insertBoard(BoardVO board) {
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession();
        int result = 0;
        try {
            String statement = "com.secure.dao.BoardDAO.insertBoard";
            // sqlSession.insert()는 결과를 int로 반환 (성공한 행의 개수)
            result = sqlSession.insert(statement, board); 
            
            // 🌟🌟🌟 핵심: DB 변경(INSERT)이므로 반드시 COMMIT! 🌟🌟🌟
            if (result > 0) {
                sqlSession.commit(); 
            }
        } catch (Exception e) {
            e.printStackTrace();
            sqlSession.rollback();
        } finally {
            sqlSession.close();
        }
        return result;
    }

    @Override
    public BoardVO selectBoard(int boardId) {
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession();
        BoardVO board = null;

        try {
            String statement = "com.secure.dao.BoardDAO.selectBoard"; 
            
            // sqlSession.selectOne(): 1개의 결과를 조회할 때 사용
            // 두 번째 인자로 넘기는 boardId가 MyBatis 쿼리로 전달됨
            board = sqlSession.selectOne(statement, boardId); 
            
        } catch (Exception e) {
            e.printStackTrace(); 
        } finally {
            sqlSession.close();
        }
        return board;
    }
    
    @Override
    public int updateViews(int boardId) {
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession();
        int result = 0;

        try {
            String statement = "com.secure.dao.BoardDAO.updateViews";
            
            // sqlSession.update(): UPDATE 쿼리 실행
            result = sqlSession.update(statement, boardId); 
            
            // 조회수 증가는 DB 변경이므로 반드시 COMMIT 해줘야 합니다.
            if (result > 0) {
                sqlSession.commit();
            }
            
        } catch (Exception e) {
            e.printStackTrace(); 
            sqlSession.rollback(); // 실패 시 롤백
        } finally {
            sqlSession.close();
        }
        return result;
    }

    @Override
    public int deleteBoard(int boardId) {
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession();
        int result = 0;
        try {
            String statement = "com.secure.dao.BoardDAO.deleteBoard"; 
            result = sqlSession.delete(statement, boardId); 
            
            // 🌟🌟🌟 핵심: DB 변경(DELETE)이므로 반드시 COMMIT! 🌟🌟🌟
            if (result > 0) {
                sqlSession.commit(); 
            }
        } catch (Exception e) {
            e.printStackTrace(); 
            sqlSession.rollback();
        } finally {
            sqlSession.close();
        }
        return result;
    }

    @Override
    public int updateBoard(BoardVO board) {
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession();
        int result = 0;
        try {
            String statement = "com.secure.dao.BoardDAO.updateBoard"; 
            result = sqlSession.update(statement, board); 
            
            // 🌟🌟🌟 핵심: DB 변경(UPDATE)이므로 반드시 COMMIT! 🌟🌟🌟
            if (result > 0) {
                sqlSession.commit(); 
            }
        } catch (Exception e) {
            e.printStackTrace(); 
            sqlSession.rollback();
        } finally {
            sqlSession.close();
        }
        return result;
    }
    
    @Override
    public List<BoardVO> selectBoardsWithPaging(CriteriaVO cri) {
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession();
        List<BoardVO> list = null;
        
        try {
            String statement = "com.secure.dao.BoardDAO.selectBoardsWithPaging";
            list = sqlSession.selectList(statement, cri); 
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sqlSession.close();
        }
        return list;
    }
    
    @Override
    public int getTotalCount(CriteriaVO cri) {
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession();
        int count = 0;
        try {
            String statement = "com.secure.dao.BoardDAO.getTotalCount";
            // count는 단일 값(Integer)을 반환하므로 selectOne을 사용
            count = sqlSession.selectOne(statement, cri); 
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sqlSession.close();
        }
        return count;
    }

    // 🚨🚨🚨 [문제 해결] 누락되었던 내가 쓴 게시물 목록 조회 메소드 구현 🚨🚨🚨
    @Override
    public List<BoardVO> selectBoardListByWriterId(String writerId) {
        SqlSession sqlSession = SqlSessionTemplate.getSqlSession();
        List<BoardVO> list = null;
        
        try {
            // 실행할 매퍼 쿼리 ID (네임스페이스 포함)
            String statement = "com.secure.dao.BoardDAO.selectBoardListByWriterId"; 
            
            // sqlSession.selectList(): 여러 개의 결과를 조회할 때 사용, writerId를 파라미터로 전달
            list = sqlSession.selectList(statement, writerId);
            
        } catch (Exception e) {
            e.printStackTrace(); 
        } finally {
            sqlSession.close();
        }
        return list;
    }

}