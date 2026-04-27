# 🔐 dong_secure - 보안 솔루션 사이트

> Custom MVC Framework를 직접 구현한 보안 솔루션 정보 제공 웹 애플리케이션

---

## 📌 프로젝트 개요

Spring 없이 Servlet/JSP 기반으로 **DispatcherServlet과 HandlerMapping을 직접 구현**하여
MVC 패턴의 동작 원리를 설계하고 적용한 개인 프로젝트입니다.

- **개발 기간**: 2024.12.01 ~ 2024.12 (3주)
- **개발 인원**: 1인

---

## 🛠️ 사용 기술

| 분류 | 기술 |
|------|------|
| Language | Java |
| Framework | Custom MVC (직접 구현, Spring 미사용) |
| View | JSP |
| ORM | MyBatis |
| DB | MySQL |
| 아키텍처 | Front Controller 패턴, Controller-Service-DAO 계층 분리 |

---

## ✨ 주요 기능

- 회원가입 / 로그인 / 마이페이지 / 회원 탈퇴
- 보안 솔루션 목록 조회, 상세 보기, 다운로드
- 보안 체크리스트 작성 → 맞춤 솔루션 매칭
- 커뮤니티 게시판 (작성/수정/삭제/검색/페이징)
- ADMIN / USER 권한 분리 및 관리자 페이지

---

## 🔒 보안 구현 내용

| 항목 | 구현 여부 | 방법 |
|------|-----------|------|
| SQL Injection 방지 | ✅ | MyBatis #{} PreparedStatement 사용 |
| View 직접 접근 차단 | ✅ | JSP를 /WEB-INF/views/에 배치 |
| 세션 기반 인증 | ✅ | 로그인 시 session.setAttribute("loginUser") |
| 관리자 권한 분리 | ✅ | Authority 값으로 ADMIN/USER 구분 |
| 비밀번호 암호화 | ❌ | 평문 저장 (미구현) |
| XSS 방어 | ❌ | 출력 인코딩 미구현 |

---

## 📁 프로젝트 구조

```
com.secure
├── controller   # Front Controller + Sub Controllers
├── service      # 비즈니스 로직
├── dao          # DB 접근 (MyBatis)
├── vo           # 데이터 객체
└── framework    # 직접 구현한 Controller 인터페이스, HandlerMapping
```

---

## 💭 회고

**잘한 점**
- Spring 없이 MVC 구조를 직접 설계하며 프레임워크 동작 원리를 몸으로 이해
- Controller-Service-DAO 역할을 명확히 분리해 구조적인 코드 작성
- MyBatis 도입으로 SQL Injection 기본 방어 적용

**부족했던 점**
- 비밀번호를 평문으로 저장해 암호화가 전혀 되지 않은 상태
- XSS 방어를 고려하지 못함
- 보안 솔루션을 주제로 만든 사이트인데 정작 보안이 부족하다는 아이러니를 완성 후에 인식

**배운 것**
- 보안은 기능 구현 이후에 붙이는 게 아니라 설계 단계부터 고려해야 한다는 점
