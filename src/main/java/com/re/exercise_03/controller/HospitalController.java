package com.re.exercise_03.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;

@Controller
public class HospitalController {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @PostConstruct
    public void init() {
        System.out.println("Tên bệnh viện: " + hospitalName);
        System.out.println("Hotline: " + hotline);
    }
}
/*
 Lợi ích của việc đưa cấu hình vào application.properties
 thay vì viết trực tiếp trong code Java:

 - Tránh hard-code dữ liệu trong chương trình
 - Dễ thay đổi thông tin mà không cần sửa source code
 - Giúp bảo trì hệ thống dễ dàng hơn
 - Tách biệt phần cấu hình và phần xử lý nghiệp vụ
 - Có thể cấu hình khác nhau cho từng môi trường
   như development, test, production
 - Giảm nguy cơ sửa nhầm logic chương trình
 - Giúp ứng dụng linh hoạt và chuyên nghiệp hơn
*/