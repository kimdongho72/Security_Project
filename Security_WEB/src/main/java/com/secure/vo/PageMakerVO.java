package com.secure.vo;

public class PageMakerVO {
    
    private CriteriaVO cri;          // 페이징 및 검색 정보 (현재 페이지, 페이지당 개수)
    private int totalCount;         // 전체 게시글 수
    private int startPage;          // 화면에 보여질 시작 페이지 번호 (예: 1, 11, 21...)
    private int endPage;            // 화면에 보여질 끝 페이지 번호 (예: 10, 20, 30...)
    private boolean prev;           // 이전 버튼 활성화 여부
    private boolean next;           // 다음 버튼 활성화 여부
    private int displayPageNum = 10; // 화면 하단에 보여줄 페이지 번호의 개수 (예: 10개)
    
    // 필수 생성자: CriteriaVO 객체를 받아야 계산 가능
    public PageMakerVO(CriteriaVO cri) {
        this.cri = cri;
    }

    // Setter: 전체 게시글 수를 설정하면 나머지 페이지 정보가 자동 계산되도록 구현
    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
        calcData(); // totalCount가 설정될 때 모든 계산을 수행
    }

    public CriteriaVO getCri() {
		return cri;
	}

	public void setCri(CriteriaVO cri) {
		this.cri = cri;
	}

	public int getStartPage() {
		return startPage;
	}

	public void setStartPage(int startPage) {
		this.startPage = startPage;
	}

	public int getEndPage() {
		return endPage;
	}

	public void setEndPage(int endPage) {
		this.endPage = endPage;
	}

	public boolean isPrev() {
		return prev;
	}

	public void setPrev(boolean prev) {
		this.prev = prev;
	}

	public boolean isNext() {
		return next;
	}

	public void setNext(boolean next) {
		this.next = next;
	}

	public int getDisplayPageNum() {
		return displayPageNum;
	}

	public void setDisplayPageNum(int displayPageNum) {
		this.displayPageNum = displayPageNum;
	}

	public int getTotalCount() {
		return totalCount;
	}

	private void calcData() {
        // 1. 화면에 보여질 끝 페이지 번호 (endPage) 계산
        // 현재 페이지(cri.getPage())를 10으로 나눈 후 올림(ceil), 10을 곱함
        // 예: 현재 페이지가 13이면 (13/10) = 1.3 -> 올림 2 -> 2 * 10 = 20
        endPage = (int) (Math.ceil(cri.getPage() / (double) displayPageNum) * displayPageNum);

        // 2. 화면에 보여질 시작 페이지 번호 (startPage) 계산
        startPage = (endPage - displayPageNum) + 1;

        // 3. 실제 끝 페이지 번호 (totalEndPage) 계산
        // 전체 글 수(totalCount) / 페이지당 글 수(perPageNum) -> 올림
        int tempEndPage = (int) (Math.ceil(totalCount / (double) cri.getPerPageNum()));

        // 4. 화면에 계산된 endPage가 실제 페이지보다 크면, 실제 끝 페이지로 조정
        if (endPage > tempEndPage) {
            endPage = tempEndPage;
        }

        // 5. 이전 버튼 (prev) 활성화 여부
        // 시작 페이지 번호가 1이 아니라면 '이전'이 필요함
        prev = startPage != 1;

        // 6. 다음 버튼 (next) 활성화 여부
        // 화면에 보이는 끝 페이지(endPage)가 실제 끝 페이지(tempEndPage)보다 작으면 '다음'이 필요함
        next = endPage < tempEndPage;
    }
    
    // --- Getter/Setter는 직접 작성해 줘. ---
    // (cri, totalCount, startPage, endPage, prev, next, displayPageNum에 대한 Getter 필요)
}