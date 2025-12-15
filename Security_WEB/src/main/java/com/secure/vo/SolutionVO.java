package com.secure.vo;

// DB에서 가져오는 모든 솔루션 정보를 담는 객체
public class SolutionVO {
    
    // 1. Solution 정보 (SOLUTION_TB)
    private int solutionNo;         // SOLUTION_NO
    private String title;           // TITLE
    private String version;         // VERSION
    private String description;     // DESCRIPTION
    private String fileName;        // FILE_NAME (업로드된 파일명)
  
    private String userId;          // USER_ID (등록자 ID)
    private String regDate;         // REG_DATE (등록일 - TO_CHAR로 String 처리)
    
    // 2. Download 기록 정보 (필요하다면)
    // 현재는 상세 페이지까지만 구현하므로 위 8개 필드만 필수!
    
    
    // ==========================================================
    // 🚨 반드시 필요한 Getter와 Setter 메서드 🚨
    // (이 부분이 MyBatis 매핑에 사용되므로 필수!)
    // ==========================================================
    
    // solutionNo
    public int getSolutionNo() {
        return solutionNo;
    }
    public void setSolutionNo(int solutionNo) {
        this.solutionNo = solutionNo;
    }

    // title
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    // version
    public String getVersion() {
        return version;
    }
    public void setVersion(String version) {
        this.version = version;
    }

    // description
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    // fileName
    public String getFileName() {
        return fileName;
    }
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }


    // userId
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }

    // regDate
    public String getRegDate() {
        return regDate;
    }
    public void setRegDate(String regDate) {
        this.regDate = regDate;
    }
    
    // 디버깅을 위한 toString (선택 사항이지만 유용함)
    @Override
    public String toString() {
        return "SolutionVO [solutionNo=" + solutionNo + ", title=" + title + ", version=" + version 
                + ", description=" + description + ", fileName=" + fileName + ", filePath="
                + ", userId=" + userId + ", regDate=" + regDate + "]";
    }
}