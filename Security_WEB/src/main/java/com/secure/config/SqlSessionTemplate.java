package com.secure.config;

import java.io.Reader;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

// MyBatis 연결을 관리하는 유틸리티 클래스
public class SqlSessionTemplate {

    // SqlSessionFactory는 앱이 실행되는 동안 한 번만 만들어서 재사용함
    private static SqlSessionFactory factory = null;
    
    // mybatis-config.xml 파일의 클래스패스 위치 (src 폴더 기준)
    private static final String CONFIG_LOCATION = "config/mybatis-config.xml";

    // 클래스가 메모리에 로드될 때 단 한 번만 실행됨
    static {
        try {
            // 1. mybatis-config.xml 파일을 읽어옴
            Reader reader = Resources.getResourceAsReader(CONFIG_LOCATION);

            // 2. SqlSessionFactoryBuilder로 factory 객체를 생성 (무거운 작업이므로 한 번만)
            factory = new SqlSessionFactoryBuilder().build(reader);
            
            reader.close();

        } catch (Exception e) {
            System.err.println("MyBatis 설정 파일 로딩 중 오류 발생: " + CONFIG_LOCATION);
            e.printStackTrace();
            // 오류 발생 시 서버가 멈추도록 예외를 다시 던짐
            throw new RuntimeException("DB 초기화 실패", e); 
        }
    }
    
    /**
     * SqlSession 객체를 얻어오는 메소드
     * @return SqlSession (DB 쿼리 실행 객체)
     */
    public static SqlSession getSqlSession() {
        // true: 오토 커밋(Auto-commit) 설정.
        // openSession()은 DB 트랜잭션을 시작하는 역할임
        return factory.openSession(true); 
    }
}