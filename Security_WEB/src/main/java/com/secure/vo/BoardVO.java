package com.secure.vo;

import java.util.Date;

public class BoardVO {

	private int boardId;
	public BoardVO() {
		super();
	}

	private String title;
	private String content;
	private String writerId;
	private Date regDate;
	private int views;

	public BoardVO(int boardId, String title, String content, String writerId, Date regDate, int views) {
		super();
		this.boardId = boardId;
		this.title = title;
		this.content = content;
		this.writerId = writerId;
		this.regDate = regDate;
		this.views = views;
	}

	public BoardVO(int boardId, String title, String content, String writerId) {
		super();
		this.boardId = boardId;
		this.title = title;
		this.content = content;
		this.writerId = writerId;
	}

	@Override
	public String toString() {
		return "BoardVO [boardId=" + boardId + ", title=" + title + ", content=" + content + ", writerId=" + writerId
				+ ", regDate=" + regDate + ", views=" + views + "]";
	}

	public int getBoardId() {
		return boardId;
	}

	public void setBoardId(int boardId) {
		this.boardId = boardId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getWriterId() {
		return writerId;
	}

	public void setWriterId(String writerId) {
		this.writerId = writerId;
	}

	public Date getRegDate() {
		return regDate;
	}

	public void setRegDate(Date regDate) {
		this.regDate = regDate;
	}

	public int getViews() {
		return views;
	}

	public void setViews(int views) {
		this.views = views;
	}

}
