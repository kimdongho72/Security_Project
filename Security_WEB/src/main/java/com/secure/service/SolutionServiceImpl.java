package com.secure.service;

import java.util.List;

import com.secure.dao.SolutionDAO;
import com.secure.dao.SolutionDAOImpl;
import com.secure.vo.SolutionVO;

public class SolutionServiceImpl implements SolutionService {

    // DAO 초기화
    private SolutionDAO solutionDAO = new SolutionDAOImpl();

    @Override
    public List<SolutionVO> getSolutionList() throws Exception {
        return solutionDAO.selectSolutionList();
    }
    
    @Override
    public SolutionVO getSolution(int solutionNo) throws Exception {
        return solutionDAO.selectSolution(solutionNo); 
    }
    
    @Override
    public void registerSolution(SolutionVO solution) throws Exception {
        // [추가] 트랜잭션 관리나 추가 비즈니스 로직이 있다면 여기에 구현
        solutionDAO.insertSolution(solution);
    }
    
  

}