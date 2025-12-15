package com.secure.vo;

public class CriteriaVO {
    // 1. 필드 선언
    private int page;          // 현재 페이지 번호
    private int perPageNum;    // 한 페이지당 보여줄 게시글 수
    private String searchType; // 검색 타입
    private String keyword;    // 검색 키워

    // 2. 기본 생성자 (기본값 설정)
    public CriteriaVO() {
        this.page = 1;
        this.perPageNum = 10;
    }

    // 3. 페이지 계산 메서드 (DB 쿼리용)
    // DB 쿼리에서 사용할 시작 인덱스
    public int getStartRow() {
        return (this.page - 1) * this.perPageNum + 1;
    }
    
    // DB 쿼리에서 사용할 끝 인덱스
    public int getEndRow() {
        return this.page * this.perPageNum;
    }

    // 4. Getter와 Setter (IDE 자동 생성으로 깔끔하게 정리)
	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getPerPageNum() {
		return perPageNum;
	}

	public void setPerPageNum(int perPageNum) {
		this.perPageNum = perPageNum;
	}

	public String getSearchType() {
		return searchType;
	}

	public void setSearchType(String searchType) {
		this.searchType = searchType;
	}

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}
}