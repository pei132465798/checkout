package org.xuyu.check_out.service;

import org.springframework.web.multipart.MultipartFile;
import org.xuyu.check_out.entity.OrderFile;

public interface FileService {
    OrderFile uploadOrderFile(Long orderId, MultipartFile file, String fileType);
}
