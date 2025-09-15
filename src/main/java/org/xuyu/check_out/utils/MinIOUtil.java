package org.xuyu.check_out.utils;


import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.http.Method;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import org.xuyu.check_out.config.MinIOConfig;

import java.util.UUID;

@Component
public class MinIOUtil {

    @Autowired
    private MinioClient minioClient;

    @Autowired
    private MinIOConfig minIOConfig;

    /**
     * 文件上传
     * @param file 上传文件
     * @param fileType 文件类型（采购合同/付款凭证/发票）
     * @return 文件访问URL
     */
    public String uploadFile(MultipartFile file, String fileType) throws Exception {
        // 生成唯一文件名（避免重复）
        String originalFileName = file.getOriginalFilename();
        String suffix = originalFileName.substring(originalFileName.lastIndexOf("."));
        String uniqueFileName = fileType + "/" + UUID.randomUUID() + suffix;

        // 上传文件到MinIO
        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(minIOConfig.getBucketName())
                        .object(uniqueFileName)
                        .stream(file.getInputStream(), file.getSize(), -1)
                        .contentType(file.getContentType())
                        .build()
        );

        // 生成文件访问URL（永久有效，可根据需求设置过期时间）
        return minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .bucket(minIOConfig.getBucketName())
                        .object(uniqueFileName)
                        .method(Method.GET)
                        .build()
        );
    }
}
