# FlexiConnect

**FlexiConnect** là nền tảng tuyển dụng trực tuyến kết nối **Ứng viên (Candidate)** và **Nhà tuyển dụng (Employer)**, tích hợp AI hỗ trợ phỏng vấn thử và gợi ý CV, cùng hệ thống thanh toán nâng cấp gói dịch vụ qua MoMo.

**Live demo:** [flexiconnectweb.onrender.com](https://flexiconnectweb.onrender.com)

---

## Mục lục

- [Tính năng chính](#tính-năng-chính)
- [Công nghệ sử dụng](#công-nghệ-sử-dụng)
- [Cấu trúc dự án](#cấu-trúc-dự-án)
- [Yêu cầu hệ thống](#yêu-cầu-hệ-thống)
- [Cài đặt & chạy dự án](#cài-đặt--chạy-dự-án)
- [Biến môi trường](#biến-môi-trường)
- [Triển khai với Docker](#triển-khai-với-docker)
- [Tác giả](#tác-giả)

---

## Tính năng chính

### Ứng viên (Candidate)
- Đăng ký/đăng nhập, quản lý hồ sơ cá nhân (kỹ năng, học vấn, kinh nghiệm làm việc)
- Tìm kiếm, xem chi tiết và ứng tuyển tin tuyển dụng
- Lưu tin (Saved Jobs), theo dõi nhà tuyển dụng yêu thích
- Theo dõi trạng thái đơn ứng tuyển đã nộp
- **Phỏng vấn thử với AI (Mock Interview)** – sinh câu hỏi và phân tích câu trả lời tự động
- **Gợi ý cải thiện CV bằng AI**
- Nâng cấp gói tài khoản qua thanh toán **MoMo**
- Nhận thông báo real-time (ứng tuyển, lịch phỏng vấn, v.v.)

### Nhà tuyển dụng (Employer)
- Đăng ký/đăng nhập riêng cho doanh nghiệp
- Quản lý hồ sơ công ty, giới thiệu công ty
- Đăng tin tuyển dụng, quản lý danh sách ứng viên đã ứng tuyển
- Xem vị trí công việc trên bản đồ (tích hợp Leaflet/Geocoding)
- Nâng cấp gói dịch vụ qua thanh toán MoMo

### Quản trị viên (Admin)
- Dashboard tổng quan hệ thống
- Quản lý người dùng, nhà tuyển dụng, tin tuyển dụng

---

## Công nghệ sử dụng

### Backend – `FlexiConnectBE`
| Thành phần | Công nghệ |
|---|---|
| Ngôn ngữ / Nền tảng | Java 17, Spring Boot 3.5.5 |
| Xác thực | Spring Security, JWT (Nimbus JOSE) |
| Dữ liệu | Spring Data JPA, MySQL |
| Realtime | Spring WebSocket |
| Tích hợp ngoài | Spring Cloud OpenFeign, n8n (AI webhook), Cloudinary (upload ảnh), MoMo Payment |
| Khác | Thymeleaf, Apache POI (Excel), ModelMapper, Lombok, Spring Mail, spring-dotenv |
| Build / Triển khai | Maven, Docker |

### Frontend – `flexiconnect-fe`
| Thành phần | Công nghệ |
|---|---|
| Framework | React 19 + Vite |
| Định tuyến | React Router DOM v7 |
| Giao diện | Tailwind CSS, Radix UI, Framer Motion, Lucide/Bootstrap Icons |
| Dữ liệu & biểu đồ | Axios, Chart.js (react-chartjs-2) |
| Bản đồ | Leaflet, React-Leaflet |
| Khác | Day.js, Sonner (toast), React Cookies |

---

## Cấu trúc dự án

```
FlexiConnect/
├── FlexiConnectBE/ # Backend (Spring Boot)
│ ├── src/main/java/com/soodthin/
│ │ ├── controllers/ # REST API endpoints
│ │ ├── services/ # Business logic
│ │ ├── entity/ # JPA entities
│ │ ├── repositories/ # Spring Data repositories
│ │ ├── dto/ # Request/Response DTOs (bao gồm AI)
│ │ ├── configs/ # Cấu hình (Security, MoMo, ...)
│ │ └── filters/ # JWT filter, ...
│ ├── Dockerfile
│ └── pom.xml
│
├── flexiconnect-fe/ # Frontend (React + Vite)
│ ├── src/
│ │ ├── pages/
│ │ │ ├── admin/ # Trang quản trị
│ │ │ ├── auth/ # Đăng nhập / Đăng ký
│ │ │ ├── candidate/ # Trang ứng viên
│ │ │ ├── employer/ # Trang nhà tuyển dụng
│ │ │ └── public/ # Trang công khai (danh sách/chi tiết job)
│ │ ├── components/
│ │ ├── layouts/
│ │ └── contexts/
│ └── package.json
│
└── README.md
```

---

## Yêu cầu hệ thống

- **Java 17** trở lên & **Maven**
- **Node.js** ≥ 18 & **Yarn** hoặc **pnpm**
- **MySQL** 8.x
- (Tuỳ chọn) **Docker** nếu muốn chạy backend bằng container

---

## Cài đặt & chạy dự án

### 1. Clone repository
```bash
git clone https://github.com/soodthin/FlexiConnect.git
cd FlexiConnect
```

### 2. Backend
```bash
cd FlexiConnectBE
```
Tạo file cấu hình biến môi trường (xem mục [Biến môi trường](#biến-môi-trường)), sau đó chạy:
```bash
mvn clean install
mvn spring-boot:run
```
Mặc định server chạy tại `http://localhost:8080`.

### 3. Frontend
```bash
cd flexiconnect-fe
yarn install # hoặc: pnpm install
yarn dev # hoặc: pnpm dev
```
Mặc định ứng dụng chạy tại `http://localhost:5173`.

---

## Biến môi trường

Sao chép file mẫu `.env.example` thành `.env` trong `FlexiConnectBE/` và `flexiconnect-fe/`, sau đó điền giá trị thật (không commit file `.env`).

| Biến | Phạm vi | Bắt buộc | Mô tả / Giá trị mẫu |
|---|---|---|---|
| `DB_URL` | BE | Có | JDBC URL MySQL (`jdbc:mysql://localhost:3306/flexiconnectdb?...`) |
| `DB_USERNAME` | BE | Có | Tài khoản MySQL |
| `DB_PASSWORD` | BE | Có | Mật khẩu MySQL |
| `JWT_SECRET` | BE | Có | Chuỗi ký JWT (tối thiểu 32 ký tự) |
| `DEV_MOMO_ENDPOINT` | BE | Tuỳ chọn | Endpoint MoMo Sandbox (`https://test-payment.momo.vn/v2/gateway/api`) |
| `DEV_PARTNER_CODE` | BE | Khi dùng MoMo | Partner code MoMo Dev |
| `DEV_ACCESS_KEY` | BE | Khi dùng MoMo | Access key MoMo Dev |
| `DEV_SECRET_KEY` | BE | Khi dùng MoMo | Secret key MoMo Dev |
| `DEV_REDIRECT_URL` | BE | Khi dùng MoMo | URL redirect sau thanh toán MoMo |
| `DEV_IPN_URL` | BE | Khi dùng MoMo | URL IPN callback của MoMo |
| `PROD_MOMO_ENDPOINT` | BE | Tuỳ chọn | Endpoint MoMo Production |
| `PROD_PARTNER_CODE` | BE | Chỉ Prod | Partner code MoMo Production (mặc định rỗng) |
| `PROD_ACCESS_KEY` | BE | Chỉ Prod | Access key MoMo Production (mặc định rỗng) |
| `PROD_SECRET_KEY` | BE | Chỉ Prod | Secret key MoMo Production (mặc định rỗng) |
| `CLOUDINARY_CLOUD_NAME` | BE | Khi upload ảnh | Tên cloud Cloudinary |
| `CLOUDINARY_API_KEY` | BE | Khi upload ảnh | API key Cloudinary |
| `CLOUDINARY_API_SECRET` | BE | Khi upload ảnh | API secret Cloudinary |
| `MAIL_HOST` | BE | Tuỳ chọn | SMTP host (mặc định `smtp.gmail.com`) |
| `MAIL_PORT` | BE | Tuỳ chọn | SMTP port (mặc định `587`) |
| `MAIL_USERNAME` | BE | Khi gửi mail | Email gửi thông báo |
| `MAIL_PASSWORD` | BE | Khi gửi mail | App password SMTP |
| `N8N_WEBHOOK_URL` | BE | Khi dùng AI CV | Webhook n8n gợi ý CV |
| `N8N_ANALYSIS_URL` | BE | Khi dùng AI Interview | Webhook n8n phân tích câu trả lời |
| `N8N_GENERATE_URL` | BE | Khi dùng AI Interview | Webhook n8n sinh câu hỏi phỏng vấn |
| `VITE_API_URL` | FE | Tuỳ chọn | URL backend API (mặc định `http://localhost:8081/api`) |

---

## Testing

Run backend unit tests with Maven:

```bash
cd FlexiConnectBE
mvn test
```

Latest verified run: **51 tests run, 0 failures, 0 errors, 0 skipped** (`BUILD SUCCESS`). Detailed test cases are listed in [docs/TEST_CASES.md](docs/TEST_CASES.md).

## Live Demo & Screenshots

- **Live demo:** [https://flexiconnectweb.onrender.com](https://flexiconnectweb.onrender.com)
- **User guide:** [docs/USER_GUIDE.md](docs/USER_GUIDE.md)

| Public Job List | Candidate Applied Jobs | Employer Dashboard |
|---|---|---|
| ![Job List](docs/screenshots/user-guide/public-job-list.png) | ![Applied Jobs](docs/screenshots/user-guide/candidate-applied.png) | ![Employer Dashboard](docs/screenshots/user-guide/employer-dashboard.png) |

---

## Triển khai với Docker

Backend đã có sẵn `Dockerfile` (multi-stage build với Maven + OpenJDK 17):

```bash
cd FlexiConnectBE
docker build -t flexiconnect-be .
docker run -p 8080:8080 --env-file .env flexiconnect-be
```

---

[@soodthin](https://github.com/soodthin)
