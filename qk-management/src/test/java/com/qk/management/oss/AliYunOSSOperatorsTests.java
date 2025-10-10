package com.qk.management.oss;

import com.qk.management.util.AliYunOSSOperators;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author ZLJ
 * @date 2025/10/10 9:15
 * @Description
 */
@SpringBootTest
public class AliYunOSSOperatorsTests {
    @Autowired
    private AliYunOSSOperators oss;
    @Test
    public void testUpload() throws Exception {
        String url = oss.upload("hello.world".getBytes(), "hello.world");
        System.out.println(url);
    }
}
