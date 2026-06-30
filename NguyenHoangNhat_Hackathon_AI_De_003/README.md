# HACKATHON AI APPLICATION IN ACTION

**Họ và tên:** Nguyễn Hoàng Nhật

**Mã sinh viên:** B24DTCN436

---

# MỤC LỤC

- Phần 1. Tái cấu trúc hệ thống để dễ mở rộng
- Phần 2. Debugging bảo mật và xử lý lỗi hệ thống
- Phần 3. Phân tích và thiết kế hệ thống với AI

---

# PHẦN 1: TÁI CẤU TRÚC HỆ THỐNG ĐỂ DỄ MỞ RỘNG

## Mục tiêu

Hệ thống ban đầu vi phạm nguyên tắc **Open/Closed Principle (OCP)** do toàn bộ logic tính giá ghế, khuyến mãi, tích điểm và thông báo được viết trong cùng một phương thức `bookTicket()`.

Mục tiêu của việc tái cấu trúc:

- Thêm loại ghế mới mà không sửa `TicketingService`
- Thêm chương trình khuyến mãi mới mà không sửa `TicketingService`
- Thay đổi cơ chế thông báo hoặc tích điểm mà không sửa `TicketingService`
- Dễ bảo trì
- Dễ mở rộng

---

# Prompt History

## Prompt 1

```
Hãy phân tích đoạn code TicketingService và chỉ ra những điểm vi phạm nguyên tắc SOLID.
```

### AI trả lời

- Vi phạm Single Responsibility Principle.
- Vi phạm Open/Closed Principle.
- Logic tính giá, giảm giá và thông báo bị gắn chặt trong một phương thức.

---

## Prompt 2

```
Hãy đề xuất cách refactor theo Strategy Pattern để xử lý việc tính giá ghế.
```

### AI đề xuất

Tạo interface

```
SeatPricingStrategy
```

Các implementation

- NormalSeatStrategy
- VipSeatStrategy
- SweetBoxSeatStrategy

---

## Prompt 3

```
Hãy tách chức năng khuyến mãi thành Strategy Pattern.
```

### AI đề xuất

```
DiscountStrategy
```

Các implementation

- StudentDiscount
- FestivalDiscount
- NoDiscount

---

## Prompt 4

```
Hãy tách chức năng thông báo và tích điểm khỏi TicketingService.
```

### AI đề xuất

Áp dụng Observer Pattern.

Tạo

- BookingObserver
- NotificationObserver
- LoyaltyObserver

---

## Prompt 5

```
Hãy thiết kế TicketingService theo đúng Open/Closed Principle.
```

### AI đề xuất

TicketingService chỉ còn nhiệm vụ

- Tính giá
- Áp dụng giảm giá
- Tạo Ticket
- Thông báo Observer

Không còn chứa if/else xử lý nghiệp vụ.

---

# Kết quả tái cấu trúc

Đã áp dụng

- Strategy Pattern
- Factory Pattern
- Observer Pattern

Cấu trúc

```
refactoring
│
├── factory
├── model
├── observer
├── service
└── strategy
```

---

## Đánh giá

### Thêm loại ghế

Ví dụ

```
PremiumSeatStrategy
```

→ Chỉ tạo class mới.

Không sửa TicketingService.

---

### Thêm khuyến mãi

Ví dụ

```
BlackFridayDiscount
```

→ Chỉ tạo class mới.

---

### Thay đổi thông báo

Ví dụ

- EmailNotificationObserver
- SMSNotificationObserver

→ Không sửa TicketingService.

---

# Kết luận phần 1

Sau khi refactor:

- Tuân thủ SOLID
- Tuân thủ Open/Closed Principle
- Dễ mở rộng
- Dễ bảo trì

---

# PHẦN 2: DEBUGGING BẢO MẬT VÀ XỬ LÝ LỖI HỆ THỐNG

## Mục tiêu

JWT sai chữ ký phát sinh

```
SignatureException
```

Server trả về

```
500 Internal Server Error
```

Yêu cầu

- Trả về 401 Unauthorized
- JSON thống nhất
- Không dùng try-catch trong Filter

---

# Prompt History

## Prompt 1

```
Phân tích nguyên nhân vì sao JwtAuthenticationFilter trả về HTTP 500.
```

### AI trả lời

Nguyên nhân

`SignatureException`

không được chuyển thành AuthenticationException.

---

## Prompt 2

```
Đề xuất cách xử lý lỗi Authentication.
```

### AI đề xuất

```
AuthenticationEntryPoint
```

---

## Prompt 3

```
Thiết kế JwtAuthenticationFilter.
```

### AI đề xuất

Filter chỉ

- Đọc JWT
- Xác thực JWT
- Thiết lập Authentication

---

## Prompt 4

```
Thiết kế AuthenticationEntryPoint.
```

### AI đề xuất

```
JwtAuthenticationEntryPoint
```

JSON

```json
{
  "error": "UNAUTHORIZED",
  "message": "Invalid JWT Token"
}
```

Status

```
401 Unauthorized
```

---

## Prompt 5

```
Giải thích vì sao không nên try-catch trong Filter.
```

### AI trả lời

- Vi phạm SRP
- Khó bảo trì
- JSON không thống nhất
- Không tận dụng Spring Security

---

# Giải pháp triển khai

```
security
│
├── config
├── dto
├── exception
├── filter
└── handler
```

Bao gồm

- JwtAuthenticationFilter
- JwtAuthenticationEntryPoint
- JwtAuthenticationException
- ErrorResponse
- SecurityConfig

---

# Luồng xử lý

```
Request

↓

JwtAuthenticationFilter

↓

JWT Parser

↓

JwtAuthenticationException

↓

AuthenticationEntryPoint

↓

401 Unauthorized

↓

JSON Response
```

---

# Kết quả

HTTP

```
401 Unauthorized
```

JSON

```json
{
  "error": "UNAUTHORIZED",
  "message": "Invalid JWT Token"
}
```

---

# Đánh giá

Đáp ứng đầy đủ

- Không còn HTTP 500
- JSON thống nhất
- Đúng Spring Security
- Dễ mở rộng

---

# Kết luận phần 2

Hệ thống đã xử lý tập trung toàn bộ lỗi xác thực bằng AuthenticationEntryPoint theo đúng chuẩn Spring Security.

---

# PHẦN 3: PHÂN TÍCH VÀ THIẾT KẾ HỆ THỐNG VỚI AI

## Thông tin dự án

Tên dự án

**Rikkei Cinema**

Mục tiêu

Xây dựng hệ thống quản lý rạp chiếu phim hỗ trợ:

- Đặt vé trực tuyến
- Quản lý người dùng
- Giá vé động
- Combo đồ ăn
- Đồng bộ ghế thời gian thực

---

# NHIỆM VỤ 1: ĐỀ XUẤT TECH STACK

## Prompt

```text
Bạn là System Architect...

(Hệ thống đặt vé rạp chiếu phim...)
```

---

## Kết quả AI đề xuất

| Thành phần | Công nghệ |
|------------|-----------|
| Backend | Spring Boot 3 |
| Frontend | ReactJS |
| Database | MySQL |
| ORM | Spring Data JPA |
| Cache | Redis |
| Authentication | Spring Security + JWT |
| Realtime | WebSocket + STOMP |
| Message Broker | RabbitMQ |
| Build Tool | Gradle |
| Container | Docker |
| Web Server | Nginx |

---

## Lý do lựa chọn

### Spring Boot

- REST API
- Dễ mở rộng
- Hệ sinh thái mạnh

### MySQL

- Transaction tốt
- Phổ biến

### Redis

- Cache
- Lưu ghế giữ chỗ

### WebSocket

- Đồng bộ ghế realtime

### JWT

- Stateless
- Hỗ trợ Mobile

### Docker

- Đồng nhất môi trường

---

## Nhận xét

Đồng ý với đề xuất.

Nếu quy mô lớn nên bổ sung

- Kubernetes
- Kafka
- API Gateway

---

# NHIỆM VỤ 2: ENTITY ANALYSIS

## Prompt

```text
Bạn là Business Analyst...
```

---

# Danh sách Entity

## User

- id
- fullName
- email
- password
- phone
- roleId

## Role

- id
- roleName

## Movie

- id
- title
- duration
- genre
- format

## Cinema

- id
- name
- address

## Room

- id
- roomName
- cinemaId

## Seat

- id
- seatNumber
- seatType
- roomId

## ShowTime

- id
- movieId
- roomId
- startTime
- endTime
- basePrice

## Booking

- id
- userId
- bookingDate
- totalPrice
- status

## Ticket

- id
- bookingId
- seatId
- showTimeId
- ticketPrice

## Payment

- id
- bookingId
- paymentMethod
- paymentStatus

## Combo

- id
- comboName
- comboPrice

## BookingCombo

- bookingId
- comboId
- quantity

## Promotion

- id
- code
- discountType
- discountValue

## LoyaltyPoint

- id
- userId
- point

---

# NHIỆM VỤ 3: ERD

## Prompt

```text
Sinh mã PlantUML để vẽ ERD.
```

---

## PlantUML

```plantuml
@startuml

entity Role {
* id
roleName
}

entity User {
* id
fullName
email
password
phone
roleId
}

entity Cinema {
* id
name
address
}

entity Room {
* id
roomName
cinemaId
}

entity Movie {
* id
title
genre
duration
format
}

entity Seat {
* id
seatNumber
seatType
roomId
}

entity ShowTime {
* id
movieId
roomId
startTime
endTime
basePrice
}

entity Booking {
* id
userId
bookingDate
totalPrice
status
}

entity Ticket {
* id
bookingId
seatId
showTimeId
ticketPrice
}

entity Payment {
* id
bookingId
paymentMethod
paymentStatus
}

entity Combo {
* id
comboName
comboPrice
}

entity BookingCombo {
bookingId
comboId
quantity
}

entity Promotion {
* id
code
discountType
discountValue
}

Role ||--o{ User
Cinema ||--o{ Room
Room ||--o{ Seat
Movie ||--o{ ShowTime
Room ||--o{ ShowTime
User ||--o{ Booking
Booking ||--o{ Ticket
Seat ||--o{ Ticket
ShowTime ||--o{ Ticket
Booking ||--|| Payment
Booking ||--o{ BookingCombo
Combo ||--o{ BookingCombo

@enduml
```

---

# Hình ERD

```
docs/
└── erd_diagram.png
```

---

# KẾT LUẬN PHẦN 3

Sau khi sử dụng AI:

- Đề xuất Tech Stack phù hợp.
- Phân tích đầy đủ Entity.
- Thiết kế ERD hoàn chỉnh.
- Đáp ứng yêu cầu nghiệp vụ.

---

# KẾT LUẬN CHUNG

Qua ba phần của Hackathon AI Application in Action, hệ thống **Rikkei Cinema** đã đạt được các mục tiêu sau:

- Tái cấu trúc hệ thống theo nguyên tắc SOLID, đặc biệt là Open/Closed Principle.
- Áp dụng Strategy Pattern, Factory Pattern và Observer Pattern giúp hệ thống dễ mở rộng và bảo trì.
- Thiết kế cơ chế xử lý lỗi xác thực tập trung bằng Spring Security AuthenticationEntryPoint.
- Xây dựng kiến trúc phần mềm phù hợp với hệ thống đặt vé rạp chiếu phim hiện đại.
- Đề xuất Tech Stack đáp ứng yêu cầu về hiệu năng, bảo mật và khả năng mở rộng.
- Phân tích các Entity và thiết kế ERD đầy đủ cho cơ sở dữ liệu.
- Tận dụng AI trong quá trình phân tích, thiết kế và tái cấu trúc nhằm nâng cao chất lượng hệ thống.