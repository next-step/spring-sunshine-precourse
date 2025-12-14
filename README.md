# spring-sunshine-precourse

## 구현 기능

- 도시 이름을 입력받아 날씨 정보를 조회하는 REST API
- 최소 5개 도시 지원 (Seoul, Tokyo, NewYork, Paris, London)
- Open-Meteo API를 통한 날씨 데이터 조회
- 현재 온도, 체감 온도, 하늘 상태, 습도 정보 제공
- 날씨 정보 한 줄 요약 기능

## 구현 전략

- Spring Boot 웹 애플리케이션으로 구현
- RestTemplate을 사용한 외부 API 호출
- 도시별 좌표 정보를 Map으로 관리
- DTO 패턴을 사용한 데이터 전송
- 서비스 레이어 분리로 비즈니스 로직 관리

## AI 도구 활용

- Amazon Q Developer를 활용하여 코드 구조 설계 및 구현
- Open-Meteo API 연동 방법 학습
- Spring Boot RestTemplate 사용법 학습
- 날씨 데이터 파싱 및 응답 형식 설계
