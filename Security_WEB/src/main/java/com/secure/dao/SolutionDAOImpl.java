package com.secure.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession; // SqlSession import

import com.secure.config.SqlSessionTemplate; // 템플릿 import
import com.secure.vo.SolutionVO;

public class SolutionDAOImpl implements SolutionDAO {
    
    // 🚨 SqlSessionTemplate 초기화 (UserDAOImpl과 동일하게)
    private SqlSessionTemplate template;
    
    // 생성자 (Singleton이 아닌 new 연산자로 초기화한다고 가정)
    public SolutionDAOImpl() {
        // DB 초기화가 여기서 터지니, 이전 UserDAOImpl처럼 인스턴스화
        this.template = new SqlSessionTemplate(); 
    }

    // ----------------------------------------------------
    // SOLUTION-001: 솔루션 목록 조회
    // ----------------------------------------------------
    @Override
    public List<SolutionVO> selectSolutionList() throws Exception {
        
        // 🚨 template.getSqlSession()을 사용하고 try-with-resources 사용
        try (SqlSession session = template.getSqlSession()) {
            
            // 쿼리 실행 (네임스페이스.쿼리ID)
            return session.selectList("com.secure.dao.SolutionDAO.selectSolutionList"); 
        } catch (Exception e) {
            e.printStackTrace();
            throw e; // Service 계층으로 예외를 던짐
        }
    }
    
    // ----------------------------------------------------
    // SOLUTION-002: 솔루션 상세 조회
    // ----------------------------------------------------
    @Override
    public SolutionVO selectSolution(int solutionNo) throws Exception {
        
        try (SqlSession session = template.getSqlSession()) {
            
            // selectOne을 직접 SqlSession 객체에서 호출
            return session.selectOne("com.secure.dao.SolutionDAO.selectSolution", solutionNo);
        } catch (Exception e) {
            e.printStackTrace();
            throw e; 
        }
    }
    
    // ----------------------------------------------------
    // 🚨 SOLUTION-004: 솔루션 등록 (INSERT) 🚨
    // ----------------------------------------------------
    @Override
    public int insertSolution(SolutionVO solution) throws Exception {
        // 템플릿의 insert() 메소드를 사용하여 SQL 실행 및 커밋 처리
        try (SqlSession session = template.getSqlSession()) {
            
            // MyBatis insert() 메소드 호출
            // 솔루션 등록은 쓰기 작업이므로, 자동 커밋이 아니라면 직접 커밋해야 함
            int result = session.insert("com.secure.dao.SolutionDAO.insertSolution", solution);
            
            // 🚨 [중요] 수동 트랜잭션 관리 시 커밋을 여기서 호출 🚨
            // template.getSqlSession()이 자동으로 커밋하지 않는다고 가정하고 추가
            if (result > 0) {
                session.commit();
            } else {
                session.rollback();
            }
            
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            throw e; 
        }
    }
    
    // ... 기타 DAO 메소드 (수정/삭제 등) ...
}
