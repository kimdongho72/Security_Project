package com.secure.dao;

import java.util.List;

import com.secure.vo.SolutionVO;

public interface SolutionDAO {
    // SOLUTION-001: 목록 조회
    List<SolutionVO> selectSolutionList() throws Exception;
    
    // SOLUTION-002: 상세 조회
    SolutionVO selectSolution(int solutionNo) throws Exception;
    int insertSolution(SolutionVO solution) throws Exception;
    
    
}