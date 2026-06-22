# BT1 - Đăng ký, đăng nhập và xác thực người dùng với JWT

Project này tập trung vào bài 1: đăng ký tài khoản, đăng nhập và bảo vệ API bằng JWT.

## Công nghệ

- Java 17
- Spring Boot 3.5.0
- Spring Security
- Spring Data JPA
- H2 Database
- JWT (`io.jsonwebtoken`)
- Lombok

## Cách chạy

```bat
gradlew.bat bootRun
```

Ứng dụng chạy tại `http://localhost:8081`.

## API chính

- `POST /api/auth/register`: đăng ký tài khoản mới.
- `POST /api/auth/login`: đăng nhập, trả về `accessToken` và `refreshToken`.
- `GET /api/secure/ping`: endpoint kiểm tra JWT, phải gửi token hợp lệ.

## Header xác thực

```text
Authorization: Bearer <accessToken>
```

## Tài khoản mẫu

- `admin@trasua.com / 123456`
- `staff@trasua.com / 123456`
- `customer@trasua.com / 123456`

## Ghi chú

- H2 Console: `http://localhost:8081/h2-console`
- JDBC URL: `jdbc:h2:mem:bt1db`
