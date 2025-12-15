// 파일 위치: src/main/java/com/secure/framework/HandlerMapping.java
package com.secure.framework;

import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import jakarta.servlet.ServletContext; // 👈 추가

public class HandlerMapping {
	
	private Map<String, Controller> mappings = new HashMap<>();
	
	// 🌟 생성자 변경: ServletContext를 인수로 받는다.
	public HandlerMapping(ServletContext context) { 
		
		Properties prop = new Properties();
        
        // WAR 배포 후 resources 폴더의 파일이 위치하는 표준 경로
		String beanPath = "/WEB-INF/classes/bean.properties"; 
        
		try (InputStream is = context.getResourceAsStream(beanPath)) { 
			
            if (is == null) {
                 throw new IllegalArgumentException("bean.properties 파일을 찾을 수 없습니다. (경로: " + beanPath + ")");
            }
            
			prop.load(is); // Properties 로드
			
			Set<Object> keys = prop.keySet();
			for(Object key : keys) {
				String uri = key.toString();
				String className = prop.getProperty(uri);
				
                // Reflection: 클래스 이름으로 객체 생성
				Class<?> clz = Class.forName(className);
				// 인수가 없는 생성자를 가져옴
				Constructor<?> constructor = clz.getDeclaredConstructor(); 
				Controller controller = (Controller)constructor.newInstance();
				
				mappings.put(uri, controller);
			}
			
			System.out.println("✅ HandlerMapping: Properties 파일에서 총 " + mappings.size() + "개의 Controller가 등록되었습니다.");
			
		} catch(Exception e) {
			System.err.println("🚨 HandlerMapping 초기화 중 오류 발생. 클래스 이름이나 파일 경로를 확인해.");
			e.printStackTrace();
            throw new RuntimeException("HandlerMapping 초기화 실패", e);
		}
	}

	public Controller getController(String uri) {
		return mappings.get(uri);
	}
}