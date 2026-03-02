package com.shivam.ordersystem.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;

@Component
@RequiredArgsConstructor
public class RateLimitFilter extends OncePerRequestFilter {
    private final StringRedisTemplate radisTemplate;
    private static final int MAX_RQST =3;
    private static final Duration WINDOW = Duration.ofMinutes(1);


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)throws ServletException, IOException {
        String ip = request.getRemoteAddr();
        //only limit order creation
        System.out.println("URI: " + request.getRequestURI());
        if(request.getRequestURI().startsWith("/api/orders")
        && request.getMethod().equalsIgnoreCase("POST")){
            String key ="rate-limit:" +ip;
            Long count= radisTemplate.opsForValue().increment(key);

            if(count == 1){
                radisTemplate.expire(key,WINDOW);
            }

            if(count!=null && count>MAX_RQST){
                response.setStatus(429);
                response.getWriter().write("Too many requests. Try again later.");
                return;
            }
        }
        System.out.println("RateLimitFilter executed");
        filterChain.doFilter(request,response);

    }

}
