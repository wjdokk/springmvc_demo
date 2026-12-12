package org.example.utils;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
import com.aliyun.sdk.service.oss2.transport.BinaryData;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class AliyunOSSOperator {


    @Autowired
    private AliyunOSSProperties aliyunOSSProperties;

    public String upload(byte[] content, String originalFilename) throws Exception {
        String dir = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM"));
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID() + suffix;
        String key = dir + "/" + newFileName;

        try (OSSClient ossClient = OSSClient.newBuilder()
                .credentialsProvider(new EnvironmentVariableCredentialsProvider())
                .region(aliyunOSSProperties.getRegion())
                .build()) {

            ossClient.putObject(PutObjectRequest.newBuilder()
                    .bucket(aliyunOSSProperties.getBucketName())
                    .key(key)
                    .body(BinaryData.fromBytes(content))
                    .build());
        }
        // 直接用region拼域名，不再需要endpoint变量
        return "https://" + aliyunOSSProperties.getBucketName() + ".oss-" + aliyunOSSProperties.getRegion() + ".aliyuncs.com/" + key;
    }
}
