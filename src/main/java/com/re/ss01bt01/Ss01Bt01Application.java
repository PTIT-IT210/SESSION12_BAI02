package com.re.ss01bt01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ss01Bt01Application {

    // Tại sao spring-boot-starter-web được gọi là một "Starter"? Nó giúp chúng ta không phải khai báo những thư viện nhỏ lẻ nào?
    // spring-boot-starter-web được gọi là một "Starter" vì nó là 1 wrapper dependency tức các dependency liên quan có chức năng giống nhau sẽ được đóng gói lại thành 1 starter dependency

    public static void main(String[] args) {
        SpringApplication.run(Ss01Bt01Application.class, args);
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
        
    }

}
