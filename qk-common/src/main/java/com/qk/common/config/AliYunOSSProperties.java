package com.qk.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author ZLJ
 * @date 2025/10/10 11:25
 * @Description
 */
@Data
@Component
@SuppressWarnings("ALL")
@ConfigurationProperties(prefix = "aliyun.oss")
public class AliYunOSSProperties {
    private String endpoint;
    private String bucketName;
    private String region;
}
