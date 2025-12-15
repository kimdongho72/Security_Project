package com.secure.service;

import com.secure.vo.SolutionVO;
import java.util.List;

public interface SolutionService {
    // 🚨 목록 조회 메소드 정의 🚨
    List<SolutionVO> getSolutionList() throws Exception;
    SolutionVO getSolution(int solutionNo) throws Exception;
    void registerSolution(SolutionVO solution) throws Exception;

    
    
}