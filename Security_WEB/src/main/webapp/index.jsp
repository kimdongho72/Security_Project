<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

<%-- 개선된 인라인 CSS 스타일 정의 (Font Awesome 아이콘 사용을 가정) --%>
<style>
/* Font Awesome 아이콘 폰트를 사용할 수 있다고 가정 */
.fas { font-family: 'Font Awesome 5 Free'; font-weight: 900; }

/* 메인 섹션 스타일링: 미니멀한 배경 */
#main-content-improved {
    padding-bottom: 80px; 
    padding-top: 50px; /* 위쪽에 공간 추가 */
    background-color: #FFFFFF;
    min-height: 500px;
    font-family: 'Malgun Gothic', 'Arial', sans-serif;
}

/* === 1. 상단 CTA (전화/견적) 섹션 스타일 === */
.cta-banner {
    display: flex;
    max-width: 1000px; /* 분할 섹션과 너비를 맞춤 */
    height: 150px; /* 높이 고정 */
    margin: 50px auto 50px auto; /* 위아래 마진 추가 */
    background-color: #0057A0; /* 메인 색상: 짙지만 덜 부담스러운 파란색 */
    color: #FFFFFF;
    border-bottom: 5px solid #003366; /* 남색으로 안정감 있는 구분선 */
    border-radius: 5px; /* 분할 섹션과 통일 */
    overflow: hidden;
}

/* CTA 개별 박스 */
.cta-box {
    flex: 1;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    padding: 15px;
}

/* CTA 구분선 */
.cta-box:first-child {
    border-right: 1px solid rgba(255, 255, 255, 0.3);
}

.cta-header {
    font-size: 1.1em;
    font-weight: 500;
    margin-bottom: 5px;
    opacity: 0.9;
}

.cta-main-text {
    font-size: 2.5em;
    font-weight: 800; /* 극도로 굵게 */
}

/* 견적 버튼 스타일 */
.cta-quote-btn {
    display: flex;
    align-items: center;
    font-size: 1.3em;
    font-weight: 700;
    color: #FFFFFF;
    text-decoration: none;
    transition: color 0.3s ease;
}

.cta-quote-btn:hover {
    color: #FFC72C; /* 호버 시 밝은 색상으로 강조 */
}

/* === 2. 메인 2분할 섹션 스타일 === */

/* 2분할 섹션 컨테이너 */
.split-box-container-improved {
    display: flex; 
    gap: 0; 
    max-width: 1000px; 
    margin: 0 auto;
    border-radius: 5px; 
    overflow: hidden; 
    box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1); 
}

/* 개별 박스 스타일: 색상 조정 및 깔끔한 폰트 */
.service-box-improved {
    flex: 1; 
    padding: 50px 30px;
    background-color: #0057A0; /* 메인 파란색 배경 */
    color: #FFFFFF;
    text-align: center;
    transition: all 0.3s ease; 
    cursor: pointer;
}

/* 마우스 오버 시 스타일: 포인트 블루로 전환 */
.service-box-improved:hover {
    background-color: #007FFF; /* 더 밝은 포인트 블루 */
    transform: scale(1.02); 
}

/* 아이콘 스타일 */
.service-icon-improved {
    font-size: 3.5em;
    color: #FFC72C; /* 노란색/금색 계열로 고급스러운 포인트 */
    margin-bottom: 15px;
    transition: color 0.3s ease;
}

/* 제목 및 설명 스타일 */
.service-title-improved {
    font-size: 1.6em;
    font-weight: 700;
    margin-bottom: 10px;
    color: #FFFFFF;
}

.service-description-improved {
    font-size: 0.95em;
    color: #DDDDDD;
    margin-bottom: 25px;
}
</style>

<section id="main-content-improved">
    <header style="text-align: center; margin-bottom: 50px;">
        <h1 style="font-size: 2.5em; font-weight: 800; color: #003366;">
            동시큐언시, 핵심 보안 서비스를 만나보세요
        </h1>
        <p style="font-size: 1.1em; color: #555555; margin-top: 10px;">
            안정적인 비즈니스 환경을 위한 전문가의 선택.
        </p>
    </header>

    <div class="split-box-container-improved">
        
        <div class="service-box-improved" onclick="location.href='${ pageContext.request.contextPath }/solution/list.do'">
            <div class="service-icon-improved">
                <i class="fas fa-shield-alt"></i> </div>
            <h2 class="service-title-improved">통합 보안 솔루션</h2>
            
            <div class="service-description-improved">
                기업/개인 환경에 최적화된 엔드포인트 방어, 침입 탐지 및 클라우드 보안 관리 서비스를 확인하세요.
            </div>
            
            <a href="${ pageContext.request.contextPath }/solution/list.do" class="btn" style="background-color: #FFFFFF; color: #0057A0; border: none; font-weight: 700; padding: 10px 20px; border-radius: 3px;">
                솔루션 자세히 보기
            </a>
        </div>
        
        <div class="service-box-improved" onclick="location.href='${ pageContext.request.contextPath }/board/list.do'" style="border-left: 1px solid rgba(255, 255, 255, 0.1);">
            <div class="service-icon-improved">
                <i class="fas fa-bullhorn"></i> </div>
            <h2 class="service-title-improved">보안 위협 게시판</h2>
            
            <div class="service-description-improved">
                최신 사이버 위협 동향, 취약점 분석 및 긴급 패치 정보를 실시간으로 공유하고 대응하세요.
            </div>
            
            <a href="${ pageContext.request.contextPath }/board/list.do" class="btn" style="background-color: #FFFFFF; color: #007FFF; border: none; font-weight: 700; padding: 10px 20px; border-radius: 3px;">
                이슈 바로가기
            </a>
        </div>
        
    </div>
    
    <div class="cta-banner">
        
        <%-- 1. 가입/고객상담 영역 (전화번호) --%>
        <div class="cta-box">
            <div class="cta-header">가입문의 / 고객상담</div>
            <div class="cta-main-text">1588-####</div>
        </div>
        
        <%-- 2. 서비스/견적 영역 (버튼) --%>
        <div class="cta-box">
            <a href="#" class="cta-quote-btn">
                <span class="cta-header"></span>
                <div style="font-size: 1.8em; font-weight: 800; margin-top: 5px;">
                    동시큐언시 견적 알아보기 
                    <i class="fas fa-chevron-right" style="font-size: 0.6em; margin-left: 10px;"></i>
                </div>
            </a>
        </div>

    </div>
    
</section>

<jsp:include page="/WEB-INF/views/include/footer.jsp" />