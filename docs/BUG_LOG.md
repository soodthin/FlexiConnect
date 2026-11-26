# Bug Log — Responsive & UI Audit

Ghi nhận các lỗi giao diện thực tế kiểm tra bằng Playwright trên trình duyệt ở `375px` (Mobile), `768px` (Tablet), `1280px` (Desktop). Ảnh chụp trước/sau lưu tại `docs/screenshots/responsive/`.

| ID | Trang | Độ rộng/thiết bị | Bước tái hiện | Mong đợi | Thực tế | Trạng thái | Commit |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| BUG-01 | `Header` (toàn site: `/applied`, `/employer-dashboard`, `/admin-*`) | `375px` (Mobile) | Đăng nhập role Candidate/Employer/Admin, mở bất kỳ trang nào ở viewport `375x900` | Header tự xuống dòng gọn trong `375px`, không tràn ngang | Thanh điều hướng bên phải (`gap-5 ml-8`) đẩy `scrollWidth` lên `713px–722px` (Candidate/Employer) và `556px` (Admin), gây tràn ngang | Fixed | `7b5f261` |
| BUG-02 | `/applied` (`Applied.jsx`) | `375px` (Mobile) | Mở `/applied` ở viewport `375px` khi có danh sách đơn ứng tuyển | Thông tin job và chi tiết trong modal xếp 1 cột trên mobile | Dùng `grid-cols-2` cố định ở dòng 152 và 190 làm nội dung bị ép hẹp | Fixed | `7b5f261` |
| BUG-03 | `/employer-dashboard` (`EmployerDashboard.jsx`) | `375px` (Mobile) | Mở `/employer-dashboard` ở viewport `375px` | Ô nhập lương min/max và tiêu đề + nút thao tác trên card job tự xuống dòng ở mobile | Ô lương dùng `flex` + `w-1/2` và header card dùng `flex justify-between` không có `sm:flex-row` | Fixed | `7b5f261` |
| BUG-04 | `/admin-users-management`, `/admin-pending-employers`, `/admin-jobposts-management` | `375px` (Mobile) | Mở các trang quản trị ở viewport `375px` | Tab, ô tìm kiếm, nút phân trang xuống dòng gọn; bảng cuộn ngang trong `overflow-x-auto` | `Tabs.List` và thanh phân trang dùng `space-x-4` không `flex-wrap`, ô search chưa `w-full sm:w-auto` | Fixed | `7b5f261` |
