// com.secure.dao.UserDAOImpl.java

package com.secure.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.secure.config.SqlSessionTemplate; // 템플릿 사용
import com.secure.vo.UserVO;

public class UserDAOImpl implements UserDAO {

    // SqlSessionTemplate을 사용하여 SqlSession을 가져옵니다.
    // 🚨 MyBatisUtil 대신 SqlSessionTemplate 사용
    private SqlSessionTemplate template = new SqlSessionTemplate(); 
    
    // ----------------------------------------------------
    // 로그인 처리
    // ----------------------------------------------------
    @Override
    // 🚨🚨 이 부분을 UserVO 하나로 받도록 수정 🚨🚨
    public UserVO selectUser(UserVO loginVO) { 
        
        try (SqlSession session = template.getSqlSession()) {
            // 이전에 VO를 만들었던 코드를 제거하고 받은 VO를 바로 사용
            return session.selectOne("com.secure.dao.UserDAO.selectUser", loginVO);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ----------------------------------------------------
    // 회원가입 처리
    // ----------------------------------------------------
    @Override
    public void insertUser(UserVO userVO) {
        // SqlSessionTemplate을 사용해 세션 획득
        SqlSession session = template.getSqlSession(); 
        try {
            // 🚨 user.xml에 정의한 쿼리 실행
            session.insert("com.secure.dao.UserDAO.insertUser", userVO);
            
            // 🚨🚨 DML 작업 완료 후 반드시 커밋 🚨🚨
            session.commit(); 
            
        } catch (Exception e) {
            e.printStackTrace();
            session.rollback(); // 🚨 오류 발생 시 롤백
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    @Override
	public int updateUser(UserVO user) throws Exception {
		
		SqlSession session = template.getSqlSession();
		int result = 0;
		
		try {
			// 1. XML에 정의된 update 쿼리 ID를 사용하여 실행
			// 네임스페이스를 'com.secure.dao.UserDAO'로 통일하여 사용한다고 가정합니다.
			result = session.update("com.secure.dao.UserDAO.updateUser", user);
			
			// 2. DML 작업이므로 반드시 커밋
			session.commit();
			
		} catch (Exception e) {
			e.printStackTrace();
			session.rollback(); // 오류 발생 시 롤백
            // 서비스 계층으로 Exception을 던져서 처리하도록 할 수도 있지만, 
            // 현재 패턴에 맞춰 롤백 후 0 (실패)을 리턴하도록 처리합니다.
			
		} finally {
			if (session != null) {
				session.close();
			}
		}
		
		return result;
	}
    
    @Override
    public int deleteUser(String userId) throws Exception {
        SqlSession session = template.getSqlSession();
        int result = 0;
        try {
            // session.delete() 사용
            result = session.delete("com.secure.dao.UserDAO.deleteUser", userId); 
            session.commit();
        } catch (Exception e) {
            session.rollback();
            throw e; // 예외를 서비스로 던져줌
        } finally {
            // template.closeSqlSession(session); // 템플릿 사용 시 필요 없을 수도 있지만, 일관성 유지를 위해 코드를 체크할 것
        }
        return result;
    }
    
    @Override
    public List<UserVO> selectAllUsers() throws Exception {
        try (SqlSession session = template.getSqlSession()) {
            // user.xml의 selectAllUsers 쿼리를 호출
            return session.selectList("com.secure.dao.UserDAO.selectAllUsers");
        }
    }
}