<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>솔루션 다운로드 진행</title>
    <style>
        .container { 
            text-align: center; 
            margin-top: 150px; /* TopMenu가 있으니 적당히 내림 */
            font-family: Arial, sans-serif;
        }
        .progress-bar {
            width: 300px;
            height: 20px;
            background-color: #f3f3f3;
            border: 1px solid #ccc;
            border-radius: 5px;
            margin: 20px auto;
        }
        .progress-fill {
            height: 100%;
            width: 0%; /* 초기 상태 */
            background-color: #4CAF50;
            border-radius: 5px;
            transition: width 2s ease-in-out; /* 2초 동안 부드럽게 채워짐 */
        }
        .status {
            font-size: 1.2em;
            font-weight: bold;
            color: #333;
        }
        /* 목록 돌아가기 버튼 스타일 추가 */
        .btn-back {
            display: inline-block;
            padding: 10px 20px;
            background-color: #3498db;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            margin-top: 20px;
            transition: background-color 0.3s;
        }
        .btn-back:hover {
            background-color: #2980b9;
        }
    </style>
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            var progressBar = document.querySelector('.progress-fill');
            var statusDiv = document.querySelector('.status');
            var completeMsg = document.querySelector('.complete-message');
            var fileName = "${fileName}"; // EL을 JS 변수로 가져옴

            // 1. 다운로드 시작 시뮬레이션
            statusDiv.textContent = "⏳ 다운로드 준비 중...";

            // 2. 100ms 후 다운로드 시작 및 프로그레스 바 채우기
            setTimeout(function() {
                statusDiv.textContent = "🚀 파일 다운로드 중: " + fileName;
                progressBar.style.width = '100%'; 
            }, 100);

            // 3. 2.1초 후 다운로드 완료 메시지 표시
            setTimeout(function() {
                statusDiv.textContent = "✅ 다운로드 완료!";
                completeMsg.style.display = 'block';
                progressBar.style.backgroundColor = '#2196F3'; 
            }, 2100); 
        });
    </script>
</head>
<body>
    
    <jsp:include page="/WEB-INF/views/include/topMenu.jsp" />

    <div class="container">
        <h1>솔루션 다운로드</h1>
        <div class="progress-bar">
            <div class="progress-fill"></div>
        </div>
        <p class="status"></p>
        
        <div class="complete-message" style="display:none; margin-top: 30px;">
            <p><strong>${fileName}</strong> 파일 전송이 성공적으로 완료되었습니다.</p>
            <a href="${pageContext.request.contextPath}/solution/list.do" class="btn-back">목록으로 돌아가기</a>
        </div>
    </div>
    
    <jsp:include page="/WEB-INF/views/include/footer.jsp" />

</body>
</html>