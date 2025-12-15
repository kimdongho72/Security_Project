// com.secure.service.UserServiceImpl.java
package com.secure.service;

import java.util.List;

import com.secure.dao.UserDAO;
import com.secure.dao.UserDAOImpl;
import com.secure.vo.UserVO;

public class UserServiceImpl implements UserService {

    // DAO 객체 생성 (DAOImpl에 의존)
    private UserDAO userDAO = new UserDAOImpl();
    
    @Override
    public UserVO authenticate(String userId, String password) {
        
        // 1. VO 객체에 ID/PW 설정
        UserVO loginUser = new UserVO();
        loginUser.setUserId(userId);
        loginUser.setPassword(password);
        
        // 2. DAO를 통해 DB 조회 및 인증 시도
        UserVO authenticatedUser = userDAO.selectUser(loginUser);
        
        // 3. 인증 결과 반환
        // (DB에서 일치하는 사용자를 찾으면 UserVO 객체가 반환되고, 없으면 null이 반환됨)
        return authenticatedUser;

        
    }
    @Override
    public void joinUser(UserVO userVO) {
        userDAO.insertUser(userVO);
    }
    
    @Override
    public int updateUserInfo(UserVO user) throws Exception {
        // DAO의 updateUser 메소드를 호출
        return userDAO.updateUser(user);
}
    
    @Override
    public int deleteUser(String userId) throws Exception {
        return userDAO.deleteUser(userId);
    }
    
    @Override
    public List<UserVO> getAllUsers() throws Exception {
        return userDAO.selectAllUsers();
    }
}