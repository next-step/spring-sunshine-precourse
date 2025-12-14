# spring-sunshine-precourse

> 도시의 이름을 입력하면 해당 도시의 날짜 정보를 조회하고, 정리해서 알려주는 웹 서비스

<br>

## 기능 목록

### 1. 도시 좌표 기반 날씨 조회

- 사용자는 도시 이름을 입력하여 날씨 정보를 조회할 수 있음
  - `Seoul, Tokyo, NewYork, Paris, London` 등 최소 5개 이상의 도시를 지원
- 서비스는 입력된 도시 이름에 해당하는 **위도(latitude)** 와 **경도(longitude)** 를 조회
  - 도시 이름 → 위도/경도 Mapping 정보는 **DB(H2)** 에 저장
- 조회된 좌표를 기반으로 외부 REST API 를 호출하여 날씨 정보를 조회

### 2. Open-Meteo API 를 활용한 날씨 정보 조회

- 외부 날씨 조회 API 로 **Open-Meteo API** 를 사용
- 조회 항목
  - 현재 기온 (temperature)
  - 체감 온도 (apparent temperature)
  - 하늘 상태 (weather code 기반)
  - 습도 (humidity)

### 3. 날씨 코드 → 설명 변환

- Open-Meteo에서 제공하는 **weather_code** 값을 사람이 이해할 수 있는 설명으로 변환
- 예시
  - `0` → 맑음
  - `2` → 부분적으로 흐림
  - `61` → 약한 비
- weather_code → 설명 Mapping 정보는 **DB(H2)** 에 저장

### 4. 날씨 요약 문장 생성

- 조회된 날씨 데이터를 기반으로 **한 줄 요약 문장**을 생성

- (예시)

  ```mathematica
  현재 서울의 기온은 3.4°C 이며, 풍속은 5.7m/s 입니다. 날씨는 흐림입니다.
  ```

<br>

## 구현 전략

### 1. 도시 이름 → 위도/경도 Mapping 구조 설계

- 도시 이름 → 위도/경도 Mapping 정보를 H2(DB) 로 관리
  - 입력된 도시 이름이 Mapping 되지 않은 경우, Exception 또는 Error 를 반환

### 2. Open-Meteo API 연동

- `WebClient` 를 활용하여 Open-Meteo API 호출
- 위도/경도 를 Query Parameter 로 전달하여 날씨 정보 조회

### 3. 날씨 코드 문자열 변환

- Open-Meteo 의 weather code 값을 사용자가 이해하기 쉬운 문자열로 변환
  - weather_code → 설명 Mapping 정보를 H2(DB) 로 관리

### 4. 간단한 한 줄 요약 문장 생성

- 조회된 날씨 정보를 기반으로 문자열 템플릿을 사용하여 문장을 생성

<br>

## AI 도구 활용 방식

- 우선적으로, 서비스의 아키텍처를 고려하여 Package 를 나누고 DB/외부 API 연동 등 다양한 기술 활용 방안 정의
- 나뉘어진 Package 의 각 역할과, H2/WebClient 활용 계획 및 Code Convention 에 대한 내용을 Cursor 에게 학습
- `README.md` 에 작성된 요구사항과 구현 전략에 맞게, Code Generate