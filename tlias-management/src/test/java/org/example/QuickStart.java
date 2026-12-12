package org.example;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
import com.aliyun.sdk.service.oss2.transport.BinaryData;

import java.io.File;
import java.nio.file.Files;

public class QuickStart {
    public static void main(String[] args) throws Exception {
        String region = "cn-beijing";
        String bucket = "webcc12";
        String key = "001.jpg";
        File file = new File("C:\\Users\\86151\\Pictures\\image.png");
        byte[] content = Files.readAllBytes(file.toPath());

        try (OSSClient client = OSSClient.newBuilder()
                .credentialsProvider(new EnvironmentVariableCredentialsProvider())
                .region(region)
                .build()) {
            client.putObject(PutObjectRequest.newBuilder()
                    .bucket(bucket)
                    .key(key)
                    .body(BinaryData.fromBytes(content))
                    .build());
            System.out.println("图片上传成功！");
        }
        System.out.println("Quick start completed");
    }
}
