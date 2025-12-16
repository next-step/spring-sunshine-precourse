# Spring Sunshine - 날씨 조회 서비스

스프링 프레임워크를 사용한 AI 기반 날씨 조회 및 복장 추천 웹 서비스입니다.

## 주요 기능

### 1. 다양한 위치 지원
- **도시**: Seoul, Tokyo, NewYork, Paris, London
- **권역**: 수도권(Sudogwon), 영남권(Yeongnam)
- **구/군**: 강남구(Gangnam), 종로구(Jongno), 마포구(Mapo)

### 2. AI 기반 날씨 요약
- Google Gemini AI를 사용한 자연어 날씨 요약
- 캐시 기능으로 비용 절약 및 성능 향상
- 토큰 사용량 및 비용 추정치 로깅

### 3. 스마트 복장 추천
- 기온, 체감온도, 날씨 상태 기반 복장 추천
- 바람, 습도 등 세부 기상 조건 고려

### 4. 사용량 추적
- 입력/출력 토큰 수 모니터링
- API 호출 비용 추정
- 캐시 사용 여부 추적

## API 엔드포인트

### 새로운 AI 기반 API

#### 1. 단일 위치 AI 요약 조회
```
GET /api/v1/weather/summary/{location}?useCache=true
```

**예시:**
```bash
curl "http://localhost:8080/api/v1/weather/summary/Seoul?useCache=true"
curl "http://localhost:8080/api/v1/weather/summary/Gangnam"
curl "http://localhost:8080/api/v1/weather/summary/Sudogwon"
```

**응답 예시:**
```json
{
  "city": "Seoul",
  "temperature": 15.2,
  "apparentTemperature": 13.8,
  "skyCondition": "부분 흐림",
  "humidity": 65.0,
  "windSpeed": 3.2,
  "aiSummary": "현재 서울의 기온은 15.2°C이며, 체감온도는 13.8°C입니다. 하늘은 부분적으로 흐리고 바람은 약합니다.",
  "clothingRecommendation": "얇은 가디건, 긴팔 티셔츠, 면바지, 청바지",
  "fromCache": false,
  "usageInfo": {
    "inputTokens": 45,
    "outputTokens": 32,
    "totalTokens": 77,
    "modelName": "gemini-2.5-flash-lite",
    "cacheUsed": false,
    "estimatedCost": 0.000013
  }
}
```

#### 2. 다중 위치 AI 요약 조회
```
GET /api/v1/weather/summary?locations=Seoul,Gangnam,Sudogwon&useCache=true
```

#### 3. 캐시 설정 변경
```
POST /api/v1/weather/cache?enabled=true
```

### 기존 호환 API

#### 기본 날씨 정보 조회
```
GET /api/v1/weather/{city}
GET /api/v1/weather?cities=Seoul,Tokyo
```

## 지원 위치 목록

| 타입 | 위치명 | 설명 |
|------|--------|------|
| 도시 | Seoul | 서울 |
| 도시 | Tokyo | 도쿄 |
| 도시 | NewYork | 뉴욕 |
| 도시 | Paris | 파리 |
| 도시 | London | 런던 |
| 구/군 | Gangnam | 강남구 |
| 구/군 | Jongno | 종로구 |
| 구/군 | Mapo | 마포구 |
| 권역 | Sudogwon | 수도권 |
| 권역 | Yeongnam | 영남권 |

## 복장 추천 기준

| 체감온도 | 추천 복장 |
|----------|----------|
| 28°C 이상 | 민소매, 반팔, 반바지, 원피스 |
| 23-27°C | 반팔, 얇은 셔츠, 반바지, 면바지 |
| 20-22°C | 얇은 가디건, 긴팔 티셔츠, 면바지, 청바지 |
| 17-19°C | 얇은 니트, 맨투맨, 가디건, 청바지 |
| 12-16°C | 자켓, 가디건, 청바지, 면바지 |
| 9-11°C | 트렌치코트, 야상, 니트, 청바지, 스타킹 |
| 5-8°C | 울코트, 히트텍, 니트, 청바지 |
| 5°C 미만 | 패딩, 두꺼운 코트, 목도리, 장갑, 기모제품 |

**추가 조건:**
- 흐림/비: 우산 필수
- 강풍(7m/s 이상): 바람막이 추천
- 고습도(80% 이상): 통풍이 잘 되는 소재 권장

## 실행 방법

```bash
./gradlew bootRun
```

## 환경 설정

`application.properties`에서 다음 설정을 확인하세요:

```properties
spring.ai.google.genai.api-key=YOUR_GEMINI_API_KEY
spring.ai.google.genai.chat.options.model=gemini-2.5-flash-lite
```