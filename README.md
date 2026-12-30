# pricebook

상품을 고르면 판매처별 가격을 싼 순서로 보여주는 쇼핑 서비스다. API와 DB 설계, 검색, 추천 로직을 직접 구현해 보려고 만드는 개인 프로젝트다.

상품과 가격은 모두 연습용 가짜 데이터다.

배포 주소: https://pricebook-z9qg.onrender.com

무료 서버라 15분 동안 접속이 없으면 꺼진다. 꺼진 뒤 처음 접속하면 켜지는 데 1분쯤 걸린다.

## 지금 되는 것

- 카테고리별 상품 목록과 최저가 보기
- 상품을 눌러 판매처별 가격 비교하기

검색과 추천은 이어서 만들 예정이다.

## 기술

Java 21, Spring Boot, PostgreSQL, Flyway, HTML/CSS/JavaScript

## 실행하기

JDK 21과 PostgreSQL 17이 필요하다.

1. DB와 계정을 만든다.

   ```sql
   CREATE ROLE pricebook LOGIN PASSWORD '비밀번호';
   CREATE DATABASE pricebook OWNER pricebook;
   ```

2. `src/main/resources/application-local.yml`을 만들고 접속 정보를 적는다. 이 파일은 Git에 올라가지 않는다.

   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://localhost:5432/pricebook
       username: pricebook
       password: 비밀번호
   ```

3. 서버를 켜고 http://localhost:8080 에 접속한다. 표와 가짜 데이터는 처음 켤 때 자동으로 만들어진다.

   ```
   ./gradlew bootRun
   ```

테스트도 같은 DB를 쓴다. 테스트가 넣은 데이터는 끝나면 되돌린다.

```
./gradlew test
```

## API

| 요청 | 하는 일 |
|---|---|
| `GET /api/categories` | 카테고리 목록 |
| `GET /api/products?categoryId=1&page=0` | 상품 목록과 최저가 |
| `GET /api/products/{id}` | 상품 상세와 판매처별 가격 |

## 배포하기

서버는 Render, DB는 Neon의 무료 요금제를 쓴다. `Dockerfile`로 빌드하고 아래 환경 변수를 넣는다.

| 이름 | 값 |
|---|---|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://주소/DB이름?sslmode=require` |
| `SPRING_DATASOURCE_USERNAME` | DB 계정 |
| `SPRING_DATASOURCE_PASSWORD` | DB 비밀번호 |

## 문서

- [기획](docs/PRD.md)
- [설계](docs/DESIGN.md)
