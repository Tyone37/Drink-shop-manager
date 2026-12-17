# Quy ước làm việc nhóm

Nhóm thống nhất thay đổi quy ước qua Pull Request (PR). Mỗi PR tập trung vào một việc để người khác có thể đọc, chạy thử và góp ý.

## 1. Chuẩn bị môi trường

Dự án dùng Java 25, Spring Boot và Salespoint Framework. Maven quản lý phiên bản thư viện trong [pom.xml](pom.xml). Cài JDK 25, Maven 3.9 và Google Chrome để chạy đầy đủ kiểm thử. Lần đầu chạy cần mạng để Maven tải thư viện và Selenium Manager tìm trình điều khiển phù hợp.

Tại thư mục chứa `pom.xml`, kiểm tra dòng Java version trong kết quả `mvn -v` rồi chạy lệnh giống CI.

```sh
mvn -v
mvn -B -ntp -DfailIfNoTests=true clean verify
```

## 2. Nhánh và quy trình làm việc

| Nhánh | Mục đích | Cách cập nhật |
| --- | --- | --- |
| `main` | Bản ổn định để demo hoặc nộp | Người phụ trách repo mở PR từ `develop` cuối sprint |
| `develop` | Tích hợp công việc của nhóm | Gộp PR đã duyệt từ nhánh làm việc |
| `feature/...`, `fix/...`, `test/...`, `docs/...`, `ci/...` | Một tính năng, bản sửa lỗi hoặc nhiệm vụ cụ thể | Tạo từ `develop` mới nhất, xóa sau khi gộp |

Khi khởi tạo repo, người phụ trách tạo `main` từ commit đầu tiên rồi tạo `develop` từ `main`. Sau đó không push trực tiếp vào hai nhánh này.

Đặt tên nhánh bằng tiếng Anh, chữ thường, nối từ bằng dấu gạch ngang. Ví dụ dưới đây giả định remote có tên `origin`.

```sh
git switch develop
git pull --ff-only origin develop
git switch -c test/quantity
# Viết test và commit các thay đổi
git fetch origin
git merge origin/develop
mvn -B -ntp -DfailIfNoTests=true clean verify
git push -u origin test/quantity
```

Mở PR từ `test/quantity` vào `develop`. Nếu có xung đột, đọc thay đổi của cả hai bên và trao đổi với người sửa cùng phần trước khi quyết định giữ hoặc bỏ mã. Chạy lại kiểm thử sau khi xử lý.

## 3. Commit

Viết theo mẫu `loại: mô tả ngắn` bằng tiếng Việt hoặc tiếng Anh. Mỗi commit giải quyết một ý và phải build được.

| Loại | Nội dung |
| --- | --- |
| `feat` | Thêm tính năng |
| `fix` | Sửa lỗi |
| `test` | Thêm hoặc sửa kiểm thử |
| `refactor` | Cải tổ mã, giữ nguyên hành vi |
| `docs` | Cập nhật tài liệu |
| `ci` | Thay đổi quy trình CI |
| `chore` | Bảo trì cấu hình hoặc thư viện |

Ví dụ `test: kiểm tra phép cộng số lượng` hoặc `ci: lưu báo cáo kiểm thử`.

## 4. Kiểm thử và CI

Đặt lớp kiểm thử trong `src/test/java`, đặt tên kết thúc bằng `Test` để Maven Surefire nhận diện. Dùng JUnit cho logic nghiệp vụ. Với Selenium, thêm `@Tag("selenium")`, chạy Chrome ở chế độ headless và luôn gọi `driver.quit()` trong `finally`.

| Phạm vi | Lệnh chạy nhanh |
| --- | --- |
| JUnit không dùng trình duyệt | `mvn test -DexcludedGroups=selenium` |
| Chỉ kiểm thử trình duyệt | `mvn test -Dgroups=selenium` |

Hai bài mẫu kiểm tra phép cộng `Quantity` của Salespoint và thao tác trên một trang HTML tối giản. Khi thêm chức năng, viết test cho hành vi thực tế. Với luồng giao diện, dùng máy chủ thử nghiệm và dữ liệu riêng để CI có thể chạy độc lập.

[GitHub Actions](.github/workflows/ci.yml) chạy khi mở hoặc cập nhật PR vào `develop` hoặc `main`, khi push lên `develop` và khi chạy thủ công.

Nếu CI lỗi, mở bước thất bại trong tab **Actions**. Khi Maven đã tạo báo cáo, tải `surefire-reports` trong mục **Artifacts** của lần chạy đó. Báo cáo được giữ 7 ngày. Trên máy cá nhân, xem `target/surefire-reports/`.

## 5. Pull Request và review

Dùng định dạng commit cho tiêu đề PR. Mô tả thay đổi, liên kết Issue nếu có, ghi cách kiểm tra và kết quả. Đính kèm ảnh khi sửa giao diện.

- [ ] Đã cập nhật nhánh đích và giải quyết xung đột.
- [ ] Đã thêm hoặc cập nhật test cho hành vi thay đổi và chạy `mvn clean verify`.
- [ ] Đã kiểm tra các file đưa vào commit, bỏ mã debug, cấu hình cá nhân, mật khẩu và thư mục `target/`.
- [ ] Đã mời ít nhất một thành viên khác review.

Người review phản hồi trong một ngày làm việc, kiểm tra chức năng, chạy lại ca liên quan và xem ảnh hưởng tới phần khác. Tác giả cập nhật trên cùng nhánh. Chỉ gộp khi đã xử lý góp ý, có ít nhất một người khác duyệt và CI đạt.

Nếu lỡ commit thông tin đăng nhập, báo ngay cho nhóm và thu hồi hoặc thay thông tin đã lộ. Xóa khỏi commit mới nhất vẫn để lại bản cũ trong lịch sử Git.
