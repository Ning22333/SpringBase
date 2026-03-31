package com.ning.utils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtils {
    /**
     * 生成JWT令牌
     * */
    public static String GenerateToken(Map<String, Object> claims) {
        return  Jwts.builder()//建立jwt令牌
                .signWith(SignatureAlgorithm.HS256,"TmluZw==")
                .addClaims(claims)//添加自定义信息
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))//设置过期时间
                .compact();//生成令牌
    }
    public static Claims ParseToken(String token) throws Exception {
        return Jwts.parser().setSigningKey("TmluZw==")//指定密钥
                .parseClaimsJws(token)//解析令牌
                .getBody();//得到自定义信息
    }
}
