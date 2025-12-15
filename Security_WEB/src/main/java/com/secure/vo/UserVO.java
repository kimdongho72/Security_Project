// com.secure.vo.UserVO.java 내부 수정

package com.secure.vo;

import java.io.Serializable;
import java.util.Date;

public class UserVO implements Serializable {
	
	private static final long serialVersionUID = 1L;
    private String userId;
    private String password;
    private String userName;
    private String email;
    // 🚨🚨🚨 이 필드를 추가합니다. 🚨🚨🚨
    private String authority; 
    private Date regDate;
    
    // ... (기존 생성자 및 Getter/Setter 유지) ...

    // 🚨🚨🚨 이 두 메서드를 새로 추가합니다. 🚨🚨🚨
    public String getAuthority() {
        return authority;
    }

    public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserVO() {
		super();
	}

	public String getUserName() {
		return userName;
	}

	
	public UserVO(String userId, String password, String userName, String email, String authority) {
		super();
		this.userId = userId;
		this.password = password;
		this.userName = userName;
		this.email = email;
		this.authority = authority;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getRegDate() {
		return regDate;
	}

	public void setRegDate(Date regDate) {
		this.regDate = regDate;
	}

	public void setAuthority(String authority) {
        this.authority = authority;
    }
    
    @Override
    public String toString() {
        return "UserVO [userId=" + userId + ", userName=" + userName + ", authority=" + authority + ", email=" + email + ", regDate=" + regDate + "]";
    }
}