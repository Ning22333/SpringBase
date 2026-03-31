package com.ning;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class ResponseController {
        @RequestMapping("/response")
        public void response(HttpServletResponse response) throws IOException {
            //1.设置响应状态码
            response.setStatus(401);
            //2.设置响应头
                response.setHeader("name","itheima");
            //3.设置响应体
                response.getWriter().write("<h1>hello responses<h1>");
        }
        //方式2：
        @RequestMapping("/response2")
       public ResponseEntity response2() throws IOException{
            return ResponseEntity
                    .status(401)
                    .header("name","itheima")
                    .body("hello response2");
        }
}
