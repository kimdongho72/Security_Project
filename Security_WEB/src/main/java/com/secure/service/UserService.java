// com.secure.service.UserService.java
package com.secure.service;

import java.util.List;

import com.secure.vo.UserVO;

public interface UserService {
    
    /**
     * 사용자 ID와 PW를 기반으로 인증을 시도합니다.
     * @param userId 사용자가 입력한 ID
     * @param password 사용자가 입력한 PW
     * @return UserVO (인증 성공 시 회원 정보), null (인증 실패 시)
     */
    UserVO authenticate(String userId, String password); 
    void joinUser(UserVO userVO);
    public int updateUserInfo(UserVO user) throws Exception;
    int deleteUser(String userId) throws Exception;
    List<UserVO> getAllUsers() throws Exception;

}