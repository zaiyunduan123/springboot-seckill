package com.jesper.seckill.redis;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.lang.annotation.*;

@Configuration
public class RedisPoolFactory {

    private static Logger log = LoggerFactory.getLogger(RedisPoolFactory.class);

    @Autowired
    RedisConfig redisConfig;

    /**
     * 将redis连接池注入spring容器
     * @return
     */
    @Bean
    public JedisPool JedisPoolFactory(){
        JedisPoolConfig config = new JedisPoolConfig();
        config.setMaxIdle(redisConfig.getPoolMaxIdle());
        config.setMaxTotal(redisConfig.getPoolMaxTotal());
        config.setMaxWaitMillis(redisConfig.getPoolMaxWait() * 1000);
        config.setTestOnBorrow(true);
        config.setTestOnReturn(true);
        
        String password = redisConfig.getPassword();
        String host = redisConfig.getHost();
        int port = redisConfig.getPort();
        int timeout = redisConfig.getTimeout() * 1000;
        
        log.info("Redis connecting to {}:{}, timeout: {}", host, port, timeout);
        
        try {
            if(password != null && password.length() > 0) {
                return new JedisPool(config, host, port, timeout, password, 0);
            } else {
                return new JedisPool(config, host, port, timeout);
            }
        } catch (Exception e) {
            log.error("Failed to create Redis pool, using dummy pool", e);
            // Return a pool that will fail gracefully
            return new JedisPool(config, host, port, timeout);
        }
    }

}
