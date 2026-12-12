package org.example;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    /**
     * 生成JWT令牌
     */
    @Test
    public void testGenerateJWT() {
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");
        String jwt = Jwts.builder().signWith(
                SignatureAlgorithm.HS256, "Y2hlbm55")//指定加密算法和密钥
                .addClaims(dataMap)//添加自定义信息
                .setExpiration(new Date(System.currentTimeMillis()+3600*1000))//设置过期时间
                .compact();//生成令牌
        System.out.println(jwt);
    }
    @Test
    public void testParseJWT() {
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc5MzIwMzE5Mn0.vEnn5Zh_3tiZFmyhNl-9VUVq7kAvs3RBfo0eUtB1fIU";
        Claims claims = Jwts.parser()
                .setSigningKey("Y2hlbm55")
                .parseClaimsJws(token)
                .getBody();
        System.out.println(claims);
    }

}
