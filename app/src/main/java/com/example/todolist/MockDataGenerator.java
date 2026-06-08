package com.example.todolist;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

public class MockDataGenerator {

    public static List<Task> generateMockTasks() {
        List<Task> tasks = new ArrayList<>();
        long now = System.currentTimeMillis();
        long day = 86400000L;

        // 1. Quá hạn (Overdue) - High Priority
        Task t1 = new Task("Hoàn thiện Design System M3", "10:00 AM", "Design", Color.parseColor("#E53935"));
        t1.setPriorityEnum(Task.Priority.HIGH);
        t1.setCategory("Design");
        t1.setDueDate(now - day); // Hôm qua
        t1.setDescription("Cần cập nhật các file Color.kt, Theme.kt theo đúng chuẩn Material 3. Đang trễ tiến độ.");
        
        List<Subtask> t1Subtasks = new ArrayList<>();
        Subtask s1 = new Subtask("Xác định mã màu chuẩn Material");
        s1.setCompleted(true);
        t1Subtasks.add(s1);
        
        Subtask s2 = new Subtask("Trải nghiệm OLED Black");
        s2.setCompleted(false);
        t1Subtasks.add(s2);

        Subtask s3 = new Subtask("Chạy UI lên máy test");
        s3.setCompleted(false);
        t1Subtasks.add(s3);
        
        t1.setSubtasks(t1Subtasks);
        t1.setProgress(33);
        
        tasks.add(t1);

        // 2. Hôm nay (Today) - High Priority
        Task t2 = new Task("Khắc phục lỗi danh sách trống", "14:30 PM", "Fix Bug", Color.parseColor("#E53935"));
        t2.setPriorityEnum(Task.Priority.HIGH);
        t2.setCategory("Bug Fix");
        t2.setDueDate(now + 3600000L); // Trong 1 giờ tới
        t2.setDescription("Tìm ra nguyên nhân khiến LiveData list trả về rỗng và fix lỗi thông qua MockDataGenerator.");
        tasks.add(t2);

        // 3. Hôm nay - Medium Priority
        Task t3 = new Task("Thiết kế lại TaskItemCard", "16:00 PM", "UX/UI", Color.parseColor("#FB8C00"));
        t3.setPriorityEnum(Task.Priority.MEDIUM);
        t3.setCategory("UI/UX");
        t3.setDueDate(now + 7200000L); // Trong 2 giờ tới
        t3.setDescription("Dùng ElevatedCard. Thêm thuộc tính SwipeToDismiss để vuốt trái vuốt phải.");
        tasks.add(t3);

        // 4. Ngày mai - Low Priority
        Task t4 = new Task("Mua cafe cho team", "08:00 AM", "Other", Color.parseColor("#43A047"));
        t4.setPriorityEnum(Task.Priority.LOW);
        t4.setCategory("Personal");
        t4.setDueDate(now + day); // Ngày mai
        t4.setDescription("Ghé quán Highland mua 5 ly cafe sữa đá cho mọi người.");
        tasks.add(t4);

        // 5. Trong tuần - Medium Priority
        Task t5 = new Task("Chuẩn bị file Thuyết trình", "09:00 AM", "Design", Color.parseColor("#FB8C00"));
        t5.setPriorityEnum(Task.Priority.MEDIUM);
        t5.setCategory("Work");
        t5.setDueDate(now + day * 3); // 3 ngày sau
        t5.setDescription("Soạn slide báo cáo tiến độ cập nhật ứng dụng Todo List bằng Jetpack Compose.");
        tasks.add(t5);

        // 6. Đã hoàn thành (Completed)
        Task t6 = new Task("Code màn hình Đăng Nhập", "08:00 AM", "UX/UI", Color.parseColor("#FB8C00"));
        t6.setPriorityEnum(Task.Priority.MEDIUM);
        t6.setCategory("Features");
        t6.setDueDate(now - day * 2); // 2 ngày trước
        t6.setProgress(100);
        t6.setDescription("Đã chuyển đổi hoàn toàn màn hình Đăng Nhập sang Compose với validation UI mới.");
        tasks.add(t6);

        // 7. Đã hoàn thành (Completed)
        Task t7 = new Task("Code màn hình Đăng Ký", "09:00 AM", "Fix Bug", Color.parseColor("#FB8C00"));
        t7.setPriorityEnum(Task.Priority.MEDIUM);
        t7.setCategory("Features");
        t7.setDueDate(now - day * 2); // 2 ngày trước
        t7.setProgress(100);
        t7.setDescription("Hoàn thành đăng ký với 4 trường thông tin, tích hợp SharedPreferences.");
        tasks.add(t7);

        // 8. Đang làm (In Progress)
        Task t8 = new Task("Tìm hiểu Navigation Component", "10:00 AM", "Other", Color.parseColor("#43A047"));
        t8.setPriorityEnum(Task.Priority.LOW);
        t8.setCategory("Learning");
        t8.setDueDate(now + day * 5); // 5 ngày sau
        t8.setProgress(40);
        t8.setDescription("Đọc doc về cách điều hướng giữa các fragment và compose interop.");
        tasks.add(t8);

        // 9. Xa hơn trong tương lai
        Task t9 = new Task("Tích hợp Room Database", "09:00 AM", "Fix Bug", Color.parseColor("#E53935"));
        t9.setPriorityEnum(Task.Priority.HIGH);
        t9.setCategory("Database");
        t9.setDueDate(now + day * 10);
        t9.setProgress(0);
        t9.setDescription("Thay thế Mock Data bằng dữ liệu thật lưu trong Room Database.");
        tasks.add(t9);

        // 10. Xa hơn
        Task t10 = new Task("Gửi file APK cho khách hàng", "15:00 PM", "Design", Color.parseColor("#E53935"));
        t10.setPriorityEnum(Task.Priority.HIGH);
        t10.setCategory("Release");
        t10.setDueDate(now + day * 12);
        t10.setDescription("Đóng gói ứng dụng, ký chứng chỉ và xuất APK gửi cho tester.");
        tasks.add(t10);

        return tasks;
    }
}
