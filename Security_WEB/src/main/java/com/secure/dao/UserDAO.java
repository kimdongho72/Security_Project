// com.secure.dao.UserDAO.java (인터페이스)

package com.secure.dao;

import java.util.List;

import com.secure.vo.UserVO;

public interface UserDAO {

    // 🚨 파라미터를 String 2개로 받도록 수정 (Controller/Service와 일치)
	UserVO selectUser(UserVO loginVO);
    
    // 회원가입 메서드
    void insertUser(UserVO userVO); 
    public int updateUser(UserVO user) throws Exception;
    int deleteUser(String userId) throws Exception;
    List<UserVO> selectAllUsers() throws Exception;
}