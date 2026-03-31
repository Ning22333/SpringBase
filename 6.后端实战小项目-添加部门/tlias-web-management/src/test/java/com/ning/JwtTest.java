package com.ning;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    /**
     * 生成JWT令牌
     * */
    @Test
    public void testGenerateJwt() {
        Map<String, Object> data = new HashMap<>();
        data.put("name", "Ning");//base64编码赋值
        data.put("age", 20);
        String compact = Jwts.builder()//建立jwt令牌
                .addClaims(data)//添加自定义信息
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))//设置过期时间
                .compact();//生成令牌
        System.out.println(compact);
        //eyJhbGciOiJub25lIn0.eyJuYW1lIjoiVG1sdVp3PT0iLCJhZ2UiOjIwLCJleHAiOjE3NzQ2OTg0MjF9.
    }
    @Test
    public void testParseJwt() {
        Claims body = Jwts.parser().setSigningKey("Ning")//指定密钥
                .parseClaimsJwt("eyJhbGciOiJub25lIn0.eyJuYW1lIjoiTmluZyIsImFnZSI6MjAsImV4cCI6MTc3NDY5ODcwOX0.")//解析令牌
                .getBody();//得到自定义信息
        System.out.println(body);
    }
}
